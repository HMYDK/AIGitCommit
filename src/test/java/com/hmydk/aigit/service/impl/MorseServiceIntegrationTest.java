package com.hmydk.aigit.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hmydk.aigit.config.ApiKeySettings;
import com.hmydk.aigit.constant.Constants;
import com.intellij.testFramework.fixtures.BasePlatformTestCase;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import org.apache.commons.lang3.tuple.Pair;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Headless IntelliJ Platform integration test for the Morse provider (issue #115).
 *
 * <p>The real IntelliJ Platform test application is booted and the plugin talks to a local mock
 * chat-completions endpoint, so the outgoing HTTP request and the SSE callbacks can be asserted
 * without an API key or a GUI.</p>
 */
public class MorseServiceIntegrationTest extends BasePlatformTestCase {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();
    private static final String MODEL_ID = "deepseek/deepseek-v4.1-flash";

    private HttpServer server;
    private String endpoint;
    private final List<CapturedRequest> requests = new ArrayList<>();
    private ApiKeySettings.ModuleConfig previousConfig;
    private String previousModule;
    private String previousReasoningEffort;

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        requests.clear();
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/v1/chat/completions", this::handleChatCompletions);
        server.start();
        endpoint = "http://127.0.0.1:" + server.getAddress().getPort() + "/v1/chat/completions";

        ApiKeySettings settings = ApiKeySettings.getInstance();
        assertNotNull("ApiKeySettings application service is not registered", settings);
        previousConfig = settings.getModuleConfigs().get(Constants.Morse);
        previousModule = settings.getSelectedModule();
        previousReasoningEffort = settings.getReasoningEffort();
        settings.getModuleConfigs().put(Constants.Morse,
                new ApiKeySettings.ModuleConfig(endpoint, "test-key"));
        settings.setSelectedModule(MODEL_ID);
        settings.setReasoningEffort(null);
    }

    @Override
    protected void tearDown() throws Exception {
        try {
            ApiKeySettings settings = ApiKeySettings.getInstance();
            if (settings != null) {
                if (previousConfig == null) {
                    settings.getModuleConfigs().remove(Constants.Morse);
                } else {
                    settings.getModuleConfigs().put(Constants.Morse, previousConfig);
                }
                settings.setSelectedModule(previousModule);
                settings.setReasoningEffort(previousReasoningEffort);
            }
        } finally {
            if (server != null) {
                server.stop(0);
                server = null;
            }
            super.tearDown();
        }
    }

    public void testStreamsSseFromMorseChatCompletionsEndpoint() throws Exception {
        StringBuilder received = new StringBuilder();
        List<Throwable> errors = new ArrayList<>();
        boolean[] completed = {false};

        new MorseService().generateCommitMessageStream(
                "write a commit message",
                received::append,
                errors::add,
                () -> completed[0] = true);

        assertEquals("feat(provider): add Morse", received.toString());
        assertTrue("onComplete callback was not invoked", completed[0]);
        assertTrue("unexpected streaming errors: " + errors, errors.isEmpty());

        assertEquals(1, requests.size());
        CapturedRequest request = requests.get(0);
        assertEquals("POST", request.method);
        assertEquals("Bearer test-key", request.firstHeader("Authorization"));
        assertTrue(request.firstHeader("Content-Type").contains("application/json"));

        JsonNode body = OBJECT_MAPPER.readTree(request.body);
        assertEquals(MODEL_ID, body.path("model").asText());
        assertTrue(body.path("stream").asBoolean());
        assertEquals("user", body.path("messages").get(0).path("role").asText());
        assertEquals("write a commit message", body.path("messages").get(0).path("content").asText());
    }

    public void testCheckNecessaryModuleConfigIsRightRequiresUrlAndKey() {
        assertTrue(new MorseService().checkNecessaryModuleConfigIsRight());

        ApiKeySettings settings = ApiKeySettings.getInstance();
        settings.getModuleConfigs().put(Constants.Morse,
                new ApiKeySettings.ModuleConfig(endpoint, ""));

        assertFalse(new MorseService().checkNecessaryModuleConfigIsRight());
    }

    public void testValidateConfigSendsProbeRequest() throws Exception {
        Pair<Boolean, String> result = new MorseService().validateConfig(Map.of(
                "url", endpoint,
                "module", "z-ai/glm-5.3-flash",
                "apiKey", "test-key"));

        assertTrue("validation should pass, but got: " + result.getRight(), result.getLeft());
        assertEquals(1, requests.size());
        JsonNode body = OBJECT_MAPPER.readTree(requests.get(0).body);
        assertEquals("z-ai/glm-5.3-flash", body.path("model").asText());
        assertEquals("hi", body.path("messages").get(0).path("content").asText());
    }

    public void testValidateConfigReportsApiError() {
        Pair<Boolean, String> result = new MorseService().validateConfig(Map.of(
                "url", endpoint,
                "module", MODEL_ID,
                "apiKey", "bad-key"));

        assertFalse("validation should fail for an invalid key", result.getLeft());
        assertTrue("error message should contain the API error: " + result.getRight(),
                result.getRight().contains("invalid api key"));
    }

    private void handleChatCompletions(HttpExchange exchange) throws IOException {
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        requests.add(new CapturedRequest(exchange.getRequestMethod(), copyHeaders(exchange), body));

        if ("Bearer bad-key".equals(firstHeader(exchange, "Authorization"))) {
            respondJson(exchange, 401,
                    "{\"error\":{\"message\":\"invalid api key\",\"type\":\"invalid_request_error\"}}");
            return;
        }

        JsonNode json = OBJECT_MAPPER.readTree(body);
        if ("hi".equals(json.path("messages").get(0).path("content").asText())) {
            respondJson(exchange, 200,
                    "{\"choices\":[{\"message\":{\"role\":\"assistant\",\"content\":\"ok\"}}]}");
            return;
        }
        respondSse(exchange);
    }

    private void respondJson(HttpExchange exchange, int statusCode, String json) throws IOException {
        byte[] response = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(statusCode, response.length);
        try (OutputStream outputStream = exchange.getResponseBody()) {
            outputStream.write(response);
        }
    }

    private void respondSse(HttpExchange exchange) throws IOException {
        String body = """
                data: {"choices":[{"delta":{"content":"feat(provider): "}}]}

                data: {"choices":[{"delta":{"content":"add Morse"}}]}

                data: [DONE]

                """;
        byte[] response = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().add("Content-Type", "text/event-stream; charset=UTF-8");
        exchange.sendResponseHeaders(200, response.length);
        try (OutputStream outputStream = exchange.getResponseBody()) {
            outputStream.write(response);
        }
    }

    private static String firstHeader(HttpExchange exchange, String name) {
        List<String> values = exchange.getRequestHeaders().get(name);
        return values == null || values.isEmpty() ? null : values.get(0);
    }

    private static Map<String, List<String>> copyHeaders(HttpExchange exchange) {
        Map<String, List<String>> copy = new HashMap<>();
        exchange.getRequestHeaders().forEach((key, values) -> copy.put(key.toLowerCase(java.util.Locale.ROOT),
                List.copyOf(values)));
        return copy;
    }

    private static final class CapturedRequest {
        private final String method;
        private final Map<String, List<String>> headers;
        private final String body;

        private CapturedRequest(String method, Map<String, List<String>> headers, String body) {
            this.method = method;
            this.headers = headers;
            this.body = body;
        }

        private String firstHeader(String name) {
            List<String> values = headers.get(name.toLowerCase(java.util.Locale.ROOT));
            return values == null || values.isEmpty() ? null : values.get(0);
        }
    }
}
