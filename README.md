Run agents in Web UI server (ADK v0.3):

```
mvn compile exec:java \
    -Dexec.mainClass="com.google.adk.web.AdkWebServer" \
    -Dexec.args="--adk.agents.source-dir=target"
```

Run agents in Web UI server (ADK v0.2):

```
mvn exec:java \
    -Dexec.mainClass="com.google.adk.web.AdkWebServer" \
    -Dexec.args="--adk.agents.source-dir=src/main/java" \
    -Dexec.classpathScope="compile"
```

Run agents in CLI:

```
mvn compile exec:java -Dexec.mainClass=agents.singletool.AgentCliRunner
```