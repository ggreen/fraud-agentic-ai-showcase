echo "------   Copy The following App properties-----------"
echo processor.remove-by-gf-search=file://$PWD/applications/integration/processors/remove-by-gf-search-processor/build/libs/remove-by-gf-search-processor-0.0.1.jar
echo processor.remove-by-gf-search.bootVersion=3
echo sink.vector-sink=file://$PWD/applications/integration/sinks/vector-sink/build/libs/vector-sink-0.0.1.jar
echo sink.vector-sink.bootVersion=3

echo processor.alert-ai-agent=maven://io.cloudnativedata:alert-ai-agent-processor:0.0.3

echo sink.alert-sink=maven://io.cloudnativedata:alert-sink:0.0.1
echo sink.alert-sink.bootVersion=3

echo sink.activity-sink=maven://io.cloudnativedata:activity-sink:0.0.1
