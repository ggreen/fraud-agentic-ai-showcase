# fraud-agentic-ai-showcase
fraud-agentic-ai-showcase


![screen.png](docs/img/fraud-ai.png)


## Reference Architecture

![fraud-spring-architecture.png](docs/img/fraud-spring-architecture.png)


Prerequisites

- [Tanzu Data Flow](https://techdocs.broadcom.com/us/en/vmware-tanzu/data-solutions/tanzu-data-flow/2-1/tdf-tanzu/getting-started.html) or [Spring Cloud Data Flow](https://enterprise.spring.io/projects/spring-cloud-dataflow)
- [GemFire](https://gemfire.dev)
- [Podman](https://podman.io/)
- [Tanzu RabbitMQ OCI](https://techdocs.broadcom.com/us/en/vmware-tanzu/data-solutions/tanzu-rabbitmq-oci/4-3.html) 
- Docker (for Greenplum)

## Getting Started

Start Ollama in Podman (if running locally)

```shell
deployments/local/ai/start-ollama.sh
```

Start GemFire

```shell
deployments/local/dataServices/gemfire/start-gemfire-local.sh
```


Start Greenplum in Docker

```shell
deployments/local/dataServices/greenplum/start-greenplum.sh
```

Start Tanzu RabbitMQ

```shell
deployments/local/dataServices/rabbitmq/start-rabbitmq.sh
```


Start Valkey

```shell
deployments/local/dataServices/valkey/start-valkey.sh
```


# Demo


Start Data Flow


Deploy applications using output from the script

```shell
deployments/local/dataServices/dataFlow/print-app-properties.sh
```

Create activities

```shell
activities-stream=http --path-pattern=activities --port=8555 | activity-sink --spring.profiles.active=greenplum 
```

```properties
app.http.spring.rabbitmq.username=vmware
app.http.spring.rabbitmq.password=tanzu
app.activity-sink.spring.rabbitmq.username=vmware
app.activity-sink.spring.rabbitmq.password=tanzu
```

**Create Fraud stream**
```shell
fraud-post-settlement-stream=:activities-stream.http > alert-ai-agent --spring.ai.model.chat=openai --spring.profiles.active="cf,llmModel"  | alert-sink
```




```properties
app.alert-sink.spring.rabbitmq.username=vmware
app.alert-sink.spring.rabbitmq.password=tanzu
app.alert-ai-agent.spring.rabbitmq.username=vmware
app.alert-ai-agent.spring.rabbitmq.password=tanzu
```



**Create Fraud stream SystemOne Model**
```shell
fraud-post-settlement-systemone-stream=:activities-stream.http > alert-ai-agent --spring.ai.model.chat=ollama --spring.profiles.active="ollama,decisionModel" --alerts.inference.batch=4 | alert-sink
```




```properties
app.alert-sink.spring.rabbitmq.username=vmware
app.alert-sink.spring.rabbitmq.password=tanzu
app.alert-ai-agent.spring.rabbitmq.username=vmware
app.alert-ai-agent.spring.rabbitmq.password=tanzu
```




Start MCP

```shell
java -jar applications/mcp/fraud-analytics/build/libs/fraud-analytics-0.0.1-SNAPSHOT.jar --spring.profiles.active="cf,greenplum"
```

Start Fraud App

```shell
java -jar applications/fraud-app/build/libs/fraud-app-0.0.1-SNAPSHOT.jar --spring.profiles.active=cf --spring.data.gemfire.pool.locators="localhost[10334]" --spring.ai.vectorstore.gemfire.host=localhost --spring.ai.vectorstore.gemfire.port=7080  --spring.ai.vectorstore.gemfire.initialize-schema=true
```


Open Application

```shell
open http://demo.cloudnativedata.io:5010
```


Create Vector Pipeline

```shell
vector-stream=http --port=7888| vector-sink  --spring.profiles.active=cf
```


```properties
app.http.spring.rabbitmq.username=vmware
app.http.spring.rabbitmq.password=tanzu
app.vector-sink.spring.rabbitmq.username=vmware
app.vector-sink.spring.rabbitmq.password=tanzu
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
./gradlew :applications:integration:processors:alert-ai-agent-processor:clean \
          :applications:integration:processors:alert-ai-agent-processor:centralBundle
```


```shell
./gradlew :applications:integration:sinks:activity-sink:clean :applications:integration:sinks:activity-sink:centralBundle

./gradlew :applications:integration:sinks:alert-sink:clean :applications:integration:sinks:alert-sink:centralBundle

./gradlew :applications:integration:sinks:vector-sink:clean :applications:integration:sinks:vector-sink:centralBundle
```