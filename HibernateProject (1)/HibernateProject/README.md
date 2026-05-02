# Hibernate Maven Project – FSAD End Exam

## Package  : com.klef.fsad.exam
## Database : fsadendexam

---

## Prerequisites
- JDK 11 or higher
- Apache Maven 3.6+
- MySQL 8.x running on localhost:3306

---

## Setup Steps

### 1. Configure Database Credentials
Open `src/main/resources/hibernate.cfg.xml` and update:
```xml
<property name="hibernate.connection.username">root</property>
<property name="hibernate.connection.password">root</property>
```
Change `root` / `root` to your actual MySQL username and password.

### 2. The database `fsadendexam` is created automatically
The JDBC URL contains `createDatabaseIfNotExist=true`.
The `course` table is created automatically via `hbm2ddl.auto=update`.

---

## Import into Eclipse / IntelliJ

### Eclipse
1. File → Import → Maven → Existing Maven Projects
2. Browse to the extracted `HibernateProject` folder → Finish
3. Right-click project → Maven → Update Project
4. Run `ClientDemo.java` as Java Application

### IntelliJ IDEA
1. File → Open → select the `HibernateProject` folder
2. IntelliJ auto-detects the Maven project; wait for indexing
3. Run `ClientDemo.main()`

---

## Operations Demonstrated

| # | Operation | Method |
|---|-----------|--------|
| I | Insert a new Course | `insertCourse(Course)` |
| II | View Course by ID | `viewCourseById(int)` |

---

## Course Entity Fields

| Column            | Java Field         | Type       | Notes              |
|-------------------|--------------------|------------|--------------------|
| course_id         | courseId           | int        | Auto-generated PK  |
| course_name       | courseName         | String     |                    |
| course_description| courseDescription  | String     |                    |
| course_date       | courseDate         | LocalDate  |                    |
| course_status     | courseStatus       | String     | Active / Inactive  |
| course_duration   | courseDuration     | String     | e.g. "6 Months"   |
| course_instructor | courseInstructor   | String     |                    |
| course_credits    | courseCredits      | int        |                    |
