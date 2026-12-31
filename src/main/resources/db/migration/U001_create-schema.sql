DROP TABLE despesas.flyway_schema_history;

DROP EXTENSION IF EXISTS "uuid-ossp";

DROP SCHEMA despesas;

DELETE FROM despesas.flyway_schema_history WHERE version = '001'