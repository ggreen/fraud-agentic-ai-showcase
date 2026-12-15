
# Demo


Deploy

```properties
source.http=maven://org.springframework.cloud.stream.app:http-source-rabbit:5.1.1
```

Start Data Flow


Deploy applications using output from the script

```shell
processor.alert-ai-agent=maven://io.cloudnativedata:alert-ai-agent-processor:0.0.4
sink.vector-sink==maven://io.cloudnativedata:vector-sink:0.0.4
sink.alert-sink=maven://io.cloudnativedata:alert-sink:0.0.5
sink.activity-sink=maven://io.cloudnativedata:activity-sink:0.0.5
```

Create activities

```shell
activities-stream=http --path-pattern=activities | activity-sink 
```

```properties
app.http.path-pattern=activities
deployer.activity-sink.cloudfoundry.services=postgres
deployer.activity-sink.cloudfoundry.env.JBP_CONFIG_OPEN_JDK_JRE="{ jre: { version: 21.+}}"
```

**Create Fraud stream**

```shell
fraud-post-settlement-stream=:activities-stream.http > alert-ai-agent --spring.ai.model.chat=openai --spring.profiles.active="cf,llmModel"  | alert-sink
```


```properties
deployer.alert-ai-agent.cloudfoundry.services=ai-models
deployer.alert-sink.cloudfoundry.services=postgres
deployer.alert-ai-agent.cloudfoundry.env.JBP_CONFIG_OPEN_JDK_JRE="{ jre: { version: 21.+}}"
deployer.alert-sink.cloudfoundry.env.JBP_CONFIG_OPEN_JDK_JRE="{ jre: { version: 21.+}}"
app.alert-ai-agent.spring.ai.model.chat=openai
app.alert-ai-agent.spring.ai.openai.chat.model=openai/gpt-oss-120b
app.alert-ai-agent.spring.ai.model.embedding=openai
app.alert-ai-agent.spring.ai.openai.embedding.model=nomic-ai/nomic-embed-text-v2-moe
app.alert-ai-agent.logging.level.org.springframework.ai=DEBUG
```


**Create Fraud stream SystemOne Model**

```shell
fraud-post-settlement-systemone-stream=:activities-stream.http > alert-ai-agent --spring.ai.model.chat=ollama --spring.profiles.active="ollama,decisionModel" --alerts.inference.batch=4 | alert-sink
```

Start MCP

```shell
java -jar applications/mcp/fraud-analytics/build/libs/fraud-analytics-0.0.1.jar --spring.profiles.active="cf,greenplum"
```

Start Fraud App

```shell
java -jar applications/fraud-app/build/libs/fraud-app-0.0.1.jar --spring.profiles.active=cf --spring.data.gemfire.pool.locators="localhost[10334]" --spring.ai.vectorstore.gemfire.host=localhost --spring.ai.vectorstore.gemfire.port=7080  --spring.ai.vectorstore.gemfire.initialize-schema=true
```


Open Application

```shell
open http://demo.cloudnativedata.io:5010
```


Create Vector Pipeline

```shell
vector-stream=http --port=7888| vector-sink  --spring.profiles.active=cf
```




## Demo Testing



Demo Storyboard: Real-Time Fraud & Alert Remediation

1. Real-Time Detection: An agent continuously intercepts account activities in real time. 
2. Risk Scoring: Leveraging an AI model, incoming events are dynamically scored into HIGH, MEDIUM, or LOW severity risk tiers. 
3. Low-Latency Alerting: Alerts and active policies are served directly from Tanzu GemFire to ensure millisecond response times. 
4. Context-Aware Recommendations: Through an AI chat assistant, users can request actionable remediation steps for flagged alerts. 
5. Unified Data Intelligence (MCP): Using Model Context Protocol (MCP) servers, the assistant contextually bridges real-time alert data in GemFire with long-term historical activity trends stored in Greenplum.


```shell
./deployments/local/scripts/post-normal-activites.sh
```

Script

1. Get Activities
```text
Provide list of current activities
```


Post Fraud Activities

```shell
./deployments/local/scripts/post-activites.sh
```


```shell
deployments/local/scripts/post-systemone-fraud-activites.sh
```
```text
Provide list of current activities
```


**Prompt**
```text
what is the standard policy when there is a Series of very small transactions within 2 minutes
```

**Add Context**
```properties
prompt=what is the standard policy when there is a Series of very small transactions within 2 minutes
context=The recommended policy to contact fraud@acme.immediately
```

**Prompt**
```text
what is the standard policy when there is a Series of very small transactions within 2 minutes
```


**Prompt**
```text
Provide a summary of our recent conversations
```

# Cleanup



```shell
./deployments/local/scripts/clean-all.sh
```


**Create Fraud Stream**
```shell
fraud-post-settlement-llm-stream=http --path-pattern=activities --port=8555 | alert-ai-agent --spring.ai.ollama.chat.options.model=llama3 --spring.profiles.active="cf,llmModel"  | alert-sink
```

------
# Building


```shell
./gradlew :applications:integration:processors:alert-ai-agent-processor:clean :applications:integration:processors:alert-ai-agent-processor:build \
          :applications:integration:processors:alert-ai-agent-processor:centralBundle
          
./gradlew :applications:integration:sinks:activity-sink:clean :applications:integration:sinks:activity-sink:build :applications:integration:sinks:activity-sink:centralBundle

./gradlew :applications:integration:sinks:alert-sink:clean :applications:integration:sinks:alert-sink:build :applications:integration:sinks:alert-sink:centralBundle

./gradlew :applications:integration:sinks:vector-sink:clean :applications:integration:sinks:vector-sink:build :applications:integration:sinks:vector-sink:centralBundle
```