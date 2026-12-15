cf push fraud-analytics-mcp  -b java_buildpack_offline -p applications/mcp/fraud-analytics/build/libs/fraud-analytics-0.0.1.jar -f deployments/cloud/cloudFoundry/dataServices/mcp/fraud-analytics-mcp.yml

cf push fraud-app  -b java_buildpack_offline -p applications/fraud-app/build/libs/fraud-app-0.0.1.jar -f deployments/cloud/cloudFoundry/apps/fraud-app.yml

cf push activity-sink -b java_buildpack_offline -p applications/integration/sinks/activity-sink/build/libs/activity-sink-0.0.5.jar -f deployments/cloud/cloudFoundry/apps/activity-sink.yml

cf push alert-sink -b java_buildpack_offline -p applications/integration/sinks/alert-sink/build/libs/alert-sink-0.0.5.jar -f deployments/cloud/cloudFoundry/apps/alert-sink.yml

cf publish-service fraud-mcp-analytic-tools-service -f deployments/cloud/cloudFoundry/apps/fraud-mcp-analytic-tools-service.yml