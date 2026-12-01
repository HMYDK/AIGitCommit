package com.hmydk.aigit.constant;

import com.hmydk.aigit.config.ApiKeySettings;

import java.util.HashMap;
import java.util.Map;

/**
 * Constants
 *
 * @author hmydk
 */
public class Constants {

    public static final String NO_FILE_SELECTED = "No file selected";
    public static final String GENERATING_COMMIT_MESSAGE = "Generating commit message...";
    public static final String TASK_TITLE = "Generating commit message";

    public static final String[] languages = {"English", "Chinese", "Japanese", "Korean", "French", "Spanish",
            "German", "Russian", "Arabic", "Portuguese"};

    // 可选的 OpenAI reasoning_effort 设置（issue #92）
    public static final String REASONING_EFFORT_DEFAULT_LABEL = "Default (not sent)";
    public static final String[] REASONING_EFFORT_LEVELS = {"low", "medium", "high"};
    public static final String[] REASONING_EFFORT_OPTIONS = {
            REASONING_EFFORT_DEFAULT_LABEL, "low", "medium", "high"
    };
    public static final String REASONING_EFFORT_HELP_TEXT =
            "<html>Optional OpenAI <code>reasoning_effort</code> request field (low / medium / high).<br/>" +
            "Default (not sent) keeps the previous request unchanged.<br/>" +
            "Only OpenAI-format providers send it; enable it only for models that support it.</html>";

    // 可调的请求超时与 prompt 体积上限（issue #96）
    public static final int DEFAULT_REQUEST_TIMEOUT_SECONDS = 60;
    public static final int MIN_REQUEST_TIMEOUT_SECONDS = 1;
    public static final int MAX_REQUEST_TIMEOUT_SECONDS = 600;
    public static final int REQUEST_TIMEOUT_STEP_SECONDS = 5;
    public static final String REQUEST_TIMEOUT_HELP_TEXT =
            "<html>Maximum time to wait for the AI provider, in seconds (1-600).<br/>" +
            "It is applied to both the connection and the response read.<br/>" +
            "Raise it when a slow model reports a read timeout; lower it to fail fast.</html>";

    public static final int DEFAULT_MAX_PROMPT_CHARACTERS = 20_000;
    public static final int MIN_MAX_PROMPT_CHARACTERS = 1_000;
    public static final int MAX_MAX_PROMPT_CHARACTERS = 200_000;
    public static final int MAX_PROMPT_CHARACTERS_STEP = 1_000;
    public static final String MAX_PROMPT_HELP_TEXT =
            "<html>Maximum size of the prompt sent to the model, in characters (1,000-200,000).<br/>" +
            "The plugin still compacts large change sets automatically;<br/>" +
            "a larger budget keeps more diff detail, a smaller one reduces latency and token usage.</html>";

    public static final String PROJECT_PROMPT_FILE_NAME = "commit-prompt.txt";
    public static final String PROJECT_PROMPT = "Project Prompt";
    public static final String CUSTOM_PROMPT = "Custom Prompt";

    // 文件忽略相关常量
    public static final String[] DEFAULT_EXCLUDE_PATTERNS = {
            "*.pb.go",           // Protocol Buffer生成文件
            "*.pb.cc",           // Protocol Buffer C++生成文件
            "*.pb.h",            // Protocol Buffer头文件
            "go.sum",            // Go依赖锁定文件
            "go.mod",            // Go模块文件（可选）
            "package-lock.json", // Node.js依赖锁定文件
            "yarn.lock",         // Yarn依赖锁定文件
            "pnpm-lock.yaml",    // PNPM依赖锁定文件
            "Cargo.lock",        // Rust依赖锁定文件
            "Pipfile.lock",      // Python依赖锁定文件
            "poetry.lock",       // Poetry依赖锁定文件
            "*.generated.*",     // 通用生成文件
            "*.gen.*",           // 生成文件简写
            "*_generated.*",     // 下划线生成文件
            "*_gen.*",           // 下划线生成文件简写
            "vendor/**",         // Go vendor目录
            "node_modules/**",   // Node.js依赖目录
            ".next/**",          // Next.js构建目录
            "dist/**",           // 构建输出目录
            "build/**",          // 构建目录
            "target/**",         // Maven/Rust构建目录
            "*.min.js",          // 压缩的JS文件
            "*.min.css",         // 压缩的CSS文件
            "*.bundle.*",        // 打包文件
            "*.chunk.*",         // 代码分块文件
            "coverage/**",       // 测试覆盖率目录
            ".nyc_output/**",    // NYC覆盖率输出
            "*.lcov",            // 覆盖率报告文件
            "*.log",             // 日志文件
            "*.tmp",             // 临时文件
            "*.temp",            // 临时文件
            ".DS_Store",         // macOS系统文件
            "Thumbs.db",         // Windows系统文件
            "*.swp",             // Vim交换文件
            "*.swo",             // Vim交换文件
            "*~"                 // 备份文件
    };

    // 将默认排除模式转换为文本格式
    public static final String DEFAULT_EXCLUDE_PATTERNS_TEXT = String.join("\n", DEFAULT_EXCLUDE_PATTERNS);

    public static final String EXCLUDE_PATTERNS_HELP_TEXT = 
            "<html>" +
            "<b>File Exclusion Rules:</b><br/>" +
            "• Supports wildcard patterns, e.g., *.pb.go matches all .pb.go files<br/>" +
            "• Supports directory patterns, e.g., vendor/** matches all files in vendor directory<br/>" +
            "• One rule per line, empty lines and lines starting with # are ignored<br/>" +
            "• Common generated files and dependency files are pre-configured, adjust as needed<br/>" +
            "<br/>" +
            "<b>Pre-configured rules include:</b><br/>" +
            "• Protocol Buffer generated files (*.pb.go, *.pb.cc, etc.)<br/>" +
            "• Dependency lock files (go.sum, package-lock.json, etc.)<br/>" +
            "• Build output directories (dist/, build/, target/, etc.)<br/>" +
            "• Compressed and bundled files (*.min.js, *.bundle.*, etc.)<br/>" +
            "• System and temporary files (.DS_Store, *.log, etc.)<br/>" +
            "</html>";

    public static String[] getAllPromptTypes() {
        return new String[]{PROJECT_PROMPT, CUSTOM_PROMPT};
    }

    public static final String Gemini = "Gemini";
    public static final String Anthropic = "Claude (Anthropic)";
    public static final String DeepSeek = "DeepSeek";
    public static final String Ollama = "Ollama";
    public static final String OpenAI_API = "OpenAI API";
    public static final String OpenAI_Compatible = "OpenAI Compatible";
    public static final String 阿里云百炼 = "阿里云百炼(Model Hub)";
    public static final String SiliconFlow = "SiliconFlow(Model Hub)";
    public static final String OpenRouter = "OpenRouter";
    public static final String OrcaRouter = "OrcaRouter";
    public static final String Morse = "Morse";
    public static final String CloudflareWorkersAI = "Cloudflare Workers AI";
    public static final String VolcEngine = "火山引擎(VolcEngine)";
    public static final String Kimi = "Kimi(Moonshot AI)";
    public static final String[] LLM_CLIENTS = {
            Gemini, Anthropic, DeepSeek, OpenAI_API, OpenAI_Compatible, OpenRouter, OrcaRouter, Morse, Ollama,
            阿里云百炼, SiliconFlow, VolcEngine, CloudflareWorkersAI, Kimi
    };

    public static final Map<String, String[]> CLIENT_MODULES = new HashMap<>() {
        {
            put(DeepSeek, new String[]{"deepseek-chat"});
            put(Gemini, new String[]{"gemini-3.1-pro-preview", "gemini-3-flash-preview", "gemini-2.5-pro", "gemini-2.5-flash", "gemini-2.5-flash-lite", "gemini-1.5-pro", "gemini-1.5-flash", "gemini-flash-latest"});
            put(Anthropic, new String[]{"claude-sonnet-5-5", "claude-haiku-5-5", "claude-opus-5-5", "claude-fable-5-2"});
            put(OpenAI_API, new String[]{""});
            put(OpenAI_Compatible, new String[]{""});
            put(SiliconFlow, new String[]{"deepseek-ai/DeepSeek-V3", "deepseek-ai/DeepSeek-V2.5", "Qwen/Qwen2.5-Coder-32B-Instruct"});
            put(Ollama, new String[]{"qwen2.5:14b", "llama3.2:3b"});
            put(CloudflareWorkersAI,
                    new String[]{"@cf/meta/llama-3.1-70b-instruct", "@cf/meta/llama-3.1-8b-instruct"});
            put(阿里云百炼, new String[]{"qwen-plus"});
            put(VolcEngine, new String[]{"deepseek-v3-241226"});
            put(OpenRouter, new String[]{"google/gemini-2.0-flash-exp:free", "meta-llama/llama-3.3-70b-instruct:free", "deepseek/deepseek-chat:free", "deepseek/deepseek-r1:free", "deepseek/deepseek-r1-zero:free"});
            put(OrcaRouter, new String[]{
                    "qwen/qwen3.8-27b-free", "orcarouter/free", "tencent/hy3-free",
                    "deepseek/deepseek-v4-flash-free", "orcarouter/auto", "openai/gpt-4o-mini",
                    "anthropic/claude-sonnet-4.6", "google/gemini-2.5-flash", "deepseek/deepseek-chat",
                    "qwen/qwen3.6-plus", "kimi/kimi-k2.6", "minimax/minimax-m2.7", "z-ai/glm-5.1"
            });
            put(Kimi, new String[]{"kimi-latest", "kimi-k2-0905-preview", "kimi-k1.5-preview", "moonshot-v1-8k", "moonshot-v1-32k", "moonshot-v1-128k"});
            put(Morse, new String[]{"deepseek/deepseek-v4.1-flash", "z-ai/glm-5.3-flash", "qwen/qwen3-coder"});
        }
    };

    public static Map<String, ApiKeySettings.ModuleConfig> moduleConfigs = new HashMap<>() {
        {
            put(Gemini, new ApiKeySettings.ModuleConfig("https://generativelanguage.googleapis.com/v1beta/models", ""));
            put(Anthropic, new ApiKeySettings.ModuleConfig("https://api.anthropic.com/v1/messages", ""));
            put(DeepSeek, new ApiKeySettings.ModuleConfig("https://api.deepseek.com/chat/completions", ""));
            put(Ollama, new ApiKeySettings.ModuleConfig("http://localhost:11434/api/generate", ""));
            put(OpenAI_API, new ApiKeySettings.ModuleConfig("https://{host}/v1/chat/completions", ""));
            put(OpenAI_Compatible, new ApiKeySettings.ModuleConfig("https://{host}/v1/chat/completions", "", ""));
            put(阿里云百炼, new ApiKeySettings.ModuleConfig("https://dashscope.aliyuncs.com/compatible-mode/v1/chat/completions", ""));
            put(SiliconFlow, new ApiKeySettings.ModuleConfig("https://api.siliconflow.cn/v1/chat/completions", ""));
            put(CloudflareWorkersAI, new ApiKeySettings.ModuleConfig(
                    "https://api.cloudflare.com/client/v4/accounts/{account_id}/ai/v1/chat/completions", ""));
            put(VolcEngine, new ApiKeySettings.ModuleConfig("https://ark.cn-beijing.volces.com/api/v3/chat/completions", ""));
            put(OpenRouter, new ApiKeySettings.ModuleConfig("https://openrouter.ai/api/v1/chat/completions", ""));
            put(OrcaRouter, new ApiKeySettings.ModuleConfig("https://api.orcarouter.ai/v1/chat/completions", ""));
            put(Kimi, new ApiKeySettings.ModuleConfig("https://api.moonshot.cn/v1/chat/completions", ""));
            put(Morse, new ApiKeySettings.ModuleConfig("https://inference.trymorse.ai/v1/chat/completions", ""));
        }
    };

    public static final Map<String, String> CLIENT_HELP_URLS = new HashMap<>() {
        {
            put(Constants.Gemini, "https://aistudio.google.com/app/apikey");
            put(Constants.Anthropic, "https://platform.claude.com/docs/en/about-claude/models/overview");
            put(Constants.DeepSeek, "https://platform.deepseek.com/api_keys");
            put(Constants.CloudflareWorkersAI, "https://developers.cloudflare.com/workers-ai/get-started/rest-api");
            put(Constants.阿里云百炼, "https://help.aliyun.com/zh/model-studio/developer-reference/get-api-key?spm=0.0.0.i7");
            put(Constants.SiliconFlow, "https://cloud.siliconflow.cn/i/lszKPlCW");
            put(Constants.OpenAI_API, "https://platform.openai.com/docs/overview");
            put(Constants.OpenAI_Compatible, "https://platform.openai.com/docs/overview");
            put(Constants.VolcEngine, "https://www.volcengine.com/docs/82379");
            put(Constants.OpenRouter, "https://openrouter.ai/settings/keys");
            put(Constants.OrcaRouter, "https://docs.orcarouter.ai/introduction");
            put(Constants.Kimi, "https://platform.moonshot.cn/console/api-keys");
            put(Constants.Morse, "https://trymorse.ai/inference");
        }
    };

    public static String getHelpText(String client) {
        return switch (client) {
            case Gemini ->
                    "<html>Get your API key from <a href='https://aistudio.google.com/app/apikey'>Google AI Studio</a></html>";
            case Anthropic -> "<html>" +
                    "<li>Get your API key from the <a href='https://console.anthropic.com/settings/keys'>Anthropic Console</a>.</li>" +
                    "<li>Uses the official Anthropic Messages API (api.anthropic.com), not an OpenAI-compatible endpoint.</li>" +
                    "<li>Current models include: claude-sonnet-5-5, claude-haiku-5-5, claude-opus-5-5, claude-fable-5-2.</li>" +
                    "</html>";
            case DeepSeek -> "<html>" +
                    "<li>Get your API key from <a href='https://platform.deepseek.com/api_keys'>platform.deepseek.com</a></li>" +
                    "<li>Current model is deepseek-v3.</li>" +
                    "<li>DeepSeek servers is not stable currently.</li>" +
                    "</html>";
            case Ollama ->
                    "<html><li>Make sure Ollama is running locally on the specified URL</li><li>API Key is not required</li></html>";
            case OpenAI_API -> "<html>" +
                    "<li>Please confirm whether the current model supports the OpenAI API format.</li>"
                    +
                    "<li>Replace {host} with the host defined in the model.</li>" +
                    "<li>Refer to the API definition on the <a href='https://platform.openai.com/docs/overview'>OpenAI Platform</a>.</li>" +
                    "</html>";
            case OpenAI_Compatible -> "<html>" +
                    "<li>Use this option for providers that support the <a href=\"https://platform.openai.com/docs/api-reference/chat\">OpenAI-compatible API</a>.</li>" +
                    "<li>Specify the full endpoint URL, for example: https://{host}/v1/chat/completions, along with your provider’s API key.</li>" +
                    "</html>";
            case CloudflareWorkersAI -> "<html>" +
                    "<li>Please refer to the <a href='https://developers.cloudflare.com/workers-ai/get-started/rest-api'>official documentation</a> for details</li>"
                    +
                    "<li>Replace {account_id} with your Cloudflare account ID</li>" +
                    "</html>";
            case 阿里云百炼 ->
                    "<html>Get your API key from <a href='https://help.aliyun.com/zh/model-studio/developer-reference/get-api-key?spm=0.0.0.i7'>" + 阿里云百炼 + "</a></html>";
            case SiliconFlow ->
                    "<html>Get your API key from <a href='https://cloud.siliconflow.cn/i/lszKPlCW'>" + SiliconFlow + "</a></html>";
            case VolcEngine ->
                    "<html>Get your API key from <a href='https://console.volcengine.com/ark/region:ark+cn-beijing/apiKey'>" + VolcEngine + "</a></html>";
            case OpenRouter -> "<html>" +
                    "<li>Get your API key from <a href='https://openrouter.ai/settings/keys'>" + OpenRouter + "</a></html></li>" +
                    "<li>Get free model from <a href='https://openrouter.ai/models?q=free'>here</a>.</li>" +
                    "</html>";
            case OrcaRouter -> "<html>" +
                    "<li>Create an API key in the OrcaRouter dashboard; keys start with sk-orca-.</li>" +
                    "<li>See the <a href='https://docs.orcarouter.ai/introduction'>official documentation</a> for provider-prefixed model IDs, or select orcarouter/auto.</li>" +
                    "</html>";
            case Kimi -> "<html>" +
                    "<li>Get your API key from <a href='https://platform.moonshot.cn/console/api-keys'>platform.moonshot.cn</a></li>" +
                    "<li>Current models include: kimi-latest, kimi-k2-0905-preview, kimi-k1.5-preview</li>" +
                    "<li>Kimi is optimized for Chinese language understanding and conversation</li>" +
                    "</html>";
            case Morse -> "<html>" +
                    "<li>Get your API key from <a href='https://trymorse.ai/inference'>trymorse.ai</a>.</li>" +
                    "<li>Morse serves open-weight models through an OpenAI-compatible chat-completions API.</li>" +
                    "<li>See the <a href='https://trymorse.ai/inference/docs'>Morse API documentation</a> for the model catalogue.</li>" +
                    "</html>";
            default -> "";
        };
    }

    /**
     * Whether the configured {@code reasoning_effort} value is sent for this client. Only clients
     * that talk to an OpenAI chat-completions endpoint use the field; Gemini, Claude (Messages API),
     * Ollama, and Cloudflare Workers AI use different request formats.
     */
    public static boolean supportsReasoningEffort(String client) {
        return !(Gemini.equals(client)
                || Anthropic.equals(client)
                || Ollama.equals(client)
                || CloudflareWorkersAI.equals(client));
    }

    /**
     * Maps a persisted reasoning effort value to the matching settings option label.
     */
    public static String toReasoningEffortOption(String value) {
        if (value != null) {
            String trimmed = value.trim();
            for (String level : REASONING_EFFORT_LEVELS) {
                if (level.equals(trimmed)) {
                    return trimmed;
                }
            }
        }
        return REASONING_EFFORT_DEFAULT_LABEL;
    }

    /**
     * Maps a settings option label back to the persisted value; an empty string means "not sent".
     */
    public static String fromReasoningEffortOption(String option) {
        if (option == null || REASONING_EFFORT_DEFAULT_LABEL.equals(option)) {
            return "";
        }
        return option.trim();
    }
}
