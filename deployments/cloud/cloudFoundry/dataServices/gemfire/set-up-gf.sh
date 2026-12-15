cf create-service-key gemfire gemfire-key

cf service-key gemfire gemfire-key

create region --name=Alert --type=PARTITION --skip-if-exists
create region --name=Activity --type=PARTITION --skip-if-exists
create region --name=SearchResults --type=PARTITION --skip-if-exists

deploy --jar=/Users/Projects/solutions/AI-ML/dev/fraud-agentic-ai-showcase/deployments/local/dataServices/gemfire/libs/gemfire-clear-region-function-1.0.1.jar
