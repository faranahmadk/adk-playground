package agents.multiagent;

import com.google.adk.agents.BaseAgent;
import com.google.adk.agents.LlmAgent;

public class NestedAgentApp {

    private static final String MODEL_ID = "gemini-2.5-flash";

    public static final BaseAgent ROOT_AGENT = createInstance();

    private NestedAgentApp() {
    }

    private static BaseAgent createInstance() {

        // Define the ResearchAgent
        LlmAgent researchAgent = LlmAgent.builder()
            .name("research_agent")
            .description("Agent to search information on given topic")
            .instruction("""
                You are a specialized research agent.
                
                1. Your only job is to find 2-3 pieces of relevant information on the given topic.
                
                2. Present the findings with citations.
                """)
            .model(MODEL_ID)
            .outputKey("research_findings")
            .build();

        // Define the SummarizerAgent
        LlmAgent summarizerAgent = LlmAgent.builder()
            .name("summarizer_agent")
            .description("Agent to summarize the content")
            .instruction("""
                Read the provided research findings: {research_findings}
                
                Create a concise summary as a bulleted list with 3-5 key points.
                """)
            .model(MODEL_ID)
            .outputKey("final_output")
            .build();

        // Define the RootAgent, which uses ResearchAgent and SummarizerAgent as sub-agents
        return LlmAgent.builder()
            .name("coordinator_agent")
            .description("Agent to coordinate with sub-agents")
            .instruction("""
                You are a research coordinator. Your goal is to answer the user's query by orchestrating a workflow.
                
                1. First, you MUST call the `research_agent` agent to find relevant information on the topic provided by the user.
                
                2. Next, after receiving the research findings, you MUST call the `summarizer_agent` agent to create a concise summary.
                
                3. Finally, present the final summary clearly to the user as your response.
                """)
            .model(MODEL_ID)
            .subAgents(researchAgent, summarizerAgent)
            //.tools(FunctionTool.create())
            .build();
    }
}