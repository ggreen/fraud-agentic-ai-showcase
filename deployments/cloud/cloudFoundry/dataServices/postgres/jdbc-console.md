cf push jdbc-sql-console-app -p /Users/Projects/solutions/RDBMS/Postgres/dev/postgres-showcase/applications/jdbc-sql-console-app/target/jdbc-sql-console-app-0.0.4-SNAPSHOT.jar


cf bind-service jdbc-sql-console-app postgres

