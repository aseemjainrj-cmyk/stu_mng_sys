# Campus Event Command Center

Java + JDBC + MySQL console application built for CA-3/CA-4 evaluation.

## Setup Instructions
1. Open MySQL and run `database/schema.sql` to create `campus_event_db` and all required tables.
2. Import the `CampusEventCommandCenter` folder into Eclipse IDE as a Java Project.
3. Add `mysql-connector-j` JAR to the project Build Path.
4. Update MySQL username and password in `src/com/campus/util/DBConnection.java`.
5. Run `src/com/campus/ui/ConsoleMenu.java`.
