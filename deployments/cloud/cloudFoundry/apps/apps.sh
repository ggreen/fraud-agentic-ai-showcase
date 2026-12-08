cf push fraud-analytics-mcp  -b java_buildpack_offline -p applications/mcp/fraud-analytics/build/libs/fraud-analytics-0.0.1-SNAPSHOT.jar -f deployments/cloud/cloudFoundry/dataServices/mcp/fraud-analytics-mcp.yml

cf push fraud-app  -b java_buildpack_offline -p applications/fraud-app/build/libs/fraud-app-0.0.1-SNAPSHOT.jar -f deployments/cloud/cloudFoundry/apps/fraud-app.yml


cf publish-service fraud-mcp-analytic-tools-service -f deployments/cloud/cloudFoundry/apps/fraud-mcp-analytic-tools-service.yml