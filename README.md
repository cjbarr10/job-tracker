# Job Application Tracker

Log in and keep track of the jobs you've applied to. Each user sees only their own applications.
There are web pages for people and a REST API for programs. Both use the same service and database.

**Built with:** Java 17+, Spring Boot 4, Spring Security, Spring Data JPA / Hibernate, MySQL, Thymeleaf, Bootstrap

## Run it

1. Install JDK 17 or newer, MySQL Server and MySQL Workbench.
2. In Workbench, open `sql/job-tracker.sql` as root and run the whole script.
3. Open this folder in IntelliJ, let it load `pom.xml`, and run `JobtrackerApplication`.
4. Go to http://localhost:8080 and log in as `cj` or `demo`. The password for both is `fun123`.

The passwords here are for running on your own computer only.
