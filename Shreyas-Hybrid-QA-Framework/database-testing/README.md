# Database Testing Suite (SQL, MySQL, JDBC)

## Ethical & Security Scope
- **NEVER** connect to or query ZigWheels' production databases.
- This suite targets an **authorized local mock MySQL database** (`zigwheels_qa_mock`) mirroring ZigWheels' core vehicle catalog, used-car listings, and bike comparison relationships.
- Database credentials are read from `config.properties` or overridden securely via JVM `-Ddb.url`, `-Ddb.username`, `-Ddb.password` / environment variables—never hardcode real secrets in version control.

## Files
- `01_schema_zigwheels_qa_mock.sql` — Normalized schema with primary/foreign keys, `CHECK` constraints, and indexes.
- `02_seed_data_zigwheels_qa_mock.sql` — Sample vehicle and listing records aligned with Phase 4 UI test data.
- `03_validation_queries.sql` — Standalone SQL QA checks (uniqueness, positive pricing, referential integrity, city aggregations).
- `src/main/java/com/zigwheels/database/DatabaseUtility.java` — Reusable Java 25 JDBC utility with `PreparedStatement` support.
- `src/test/java/com/zigwheels/tests/DatabaseValidationTest.java` — TestNG JDBC validation suite (auto-skips cleanly via `SkipException` if local MySQL is not running).

## Setup & Execution
```bash
# 1. Initialize local MySQL mock database
mysql -u root -p < database-testing/01_schema_zigwheels_qa_mock.sql
mysql -u root -p < database-testing/02_seed_data_zigwheels_qa_mock.sql

# 2. Run SQL validation queries
mysql -u root -p < database-testing/03_validation_queries.sql

# 3. Run JDBC TestNG validation tests
mvn test -Dtest=DatabaseValidationTest \
  -Ddb.url=jdbc:mysql://localhost:3306/zigwheels_qa_mock \
  -Ddb.username=qa_user \
  -Ddb.password=YOUR_LOCAL_PASSWORD
```
> **Environment Note:** MySQL Server is not installed in this sandbox VM. `DatabaseUtility.java` and `DatabaseValidationTest.java` were previously compiled with Java 21 + `mysql-connector-j 9.1.0`; `DatabaseValidationTest` skips gracefully when MySQL is unavailable (`SKIPPED` / `NOT TESTED` against live MySQL).
