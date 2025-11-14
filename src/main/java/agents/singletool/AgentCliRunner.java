package agents.singletool;

import com.google.adk.agents.RunConfig;
import com.google.adk.events.Event;
import com.google.adk.runner.InMemoryRunner;
import com.google.adk.sessions.Session;
import com.google.genai.types.Content;
import com.google.genai.types.Part;
import io.reactivex.rxjava3.core.Flowable;

import java.util.Scanner;

import static java.nio.charset.StandardCharsets.UTF_8;

public class AgentCliRunner {

    public static void main(String[] args) {
        // "runtime settings" for the agent
        RunConfig runConfig = RunConfig.builder().build();
        // define an engine for executing the agent
        InMemoryRunner runner = new InMemoryRunner(HelloTimeAgent.getInstance());
        // create a session for the user (short-term memory of the conversation)
        Session session = runner
            .sessionService()
            // runner.appName() == HelloTimeAgent.getInstance().name()
            .createSession(runner.appName(), "user1234")
            .blockingGet();

        try (Scanner scanner = new Scanner(System.in, UTF_8)) {
            while (true) {
                System.out.print("\nFaran > ");
                String userInput = scanner.nextLine();
                if ("quit".equalsIgnoreCase(userInput)) {
                    break;
                }
                // Convert user input to ADK message format
                Content userMsg = Content.fromParts(Part.fromText(userInput));

                // Get response stream and extract final answer
                Flowable<Event> events = runner.runAsync(session.userId(), session.id(), userMsg, runConfig);

                System.out.print("\nAgent > ");

                // Print everything - messages, tool calls etc.
                events.blockingForEach(event -> {
                    if (event.finalResponse()) {
                        System.out.println(event.stringifyContent());
                    }
                });
            }
        }
    }
}