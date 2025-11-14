package agents.search;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.GoogleSearchTool;

public class BasicSearchAgent {

    public static final BaseAgent ROOT_AGENT = init();

    private static BaseAgent init() {
        return LlmAgent.builder()
            .name("basic_search_agent")
            .description("Agent to answer questions using Google Search.")
            .instruction("I can answer your questions by searching the internet. Just ask me anything!")
            .model("gemini-2.5-pro")
            .tools(new GoogleSearchTool())
            .build();
    }
}
