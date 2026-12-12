# Deliberation

A web application for running a university's Bachelor programs end to end: institutions, programs, modules and professors; online registration and enrollment of students; grade entry; and the **deliberation** that turns raw grades into validated modules, semesters and levels, with PDF and Excel reports at every step.

Built with Spring Boot and server-rendered JSP pages. One `docker compose` command starts the whole stack with sample data.

**Author:** Ziad Bougrine

---

## Quick start (Docker)

You need Docker with Compose v2. Nothing else: Java, Maven and MySQL all run in containers.

```bash
git clone https://github.com/DerZiad/Deliberation.git
cd deliberation
docker compose up -d --build
```

The first build downloads Maven dependencies and takes a few minutes. Then open:

| What | URL |
| --- | --- |
| Application | http://localhost:8080 |
| Mailpit (catches every email the app sends) | http://localhost:8025 |
| MySQL | `localhost:3306`, database `deliberation`, user `deliberation` / `deliberation` |

Follow the startup with `docker compose logs -f app`. The app is ready when it prints `Started DeliberationNewVersionApplication`.

Stop everything with `docker compose down`. Add `-v` to also delete the database volume and start fresh next time.

### Port already in use?

Copy `.env.example` to `.env` and change the ports, for example:

```bash
cp .env.example .env
# then edit .env:
APP_PORT=8088
APP_URL=http://localhost:8088
```

and run `docker compose up -d` again.

---

## Sign in

The administrator account is created on first start from `ADMIN_USERNAME` / `ADMIN_PASSWORD`.

With `DEMO_DATA=true` (the default in Docker) the app also fills an empty database with a small, realistic data set: two institutions, three programs (Computer Science, Applied Mathematics, Software Engineering) with their levels and semesters, a few modules and elements, four professors and eight student registrations, six of them already enrolled.

| Role | Username | Password | Lands on |
| --- | --- | --- | --- |
| Administrator | `admin` | `admin123` | `/admin` |
| Professor, head of Computer Science | `alice.martin@deliberation.local` | `martin` | `/professor` |
| Professor | `michael.lee@deliberation.local` | `lee` | `/professor` |
| Student | `emma.wilson@student.local` | `wilson` | `/student/view` |

Demo passwords are the person's last name in lowercase. Change them before using the app with real people, and set `DEMO_DATA=false` for a real deployment.

---

## What it does

**Administrators**
- Manage institutions, programs, levels, semesters, modules (simple or made of several elements) and professors.
- Review online registrations, enroll students administratively (one by one or from an Excel file) and pedagogically.
- Edit any grade, run deliberations by element, module, semester or level, and download the result as PDF or Excel.
- Follow every change in the activity log.

**Professors**
- See the elements they teach, the enrolled students, and enter regular and retake exam grades.
- Module heads adjust element coefficients and deliberate their modules.
- Program heads adjust module coefficients and validation grades, and deliberate semesters and levels of their program.

**Students**
- Register online from the landing page and confirm by email.
- See their grades per semester after deliberation and download a transcript.
- Download an enrollment certificate.

Everyone can change their username and password from **Account settings**.

### How a deliberation works

1. Professors enter element grades (regular session, then retake).
2. An element or module deliberation computes the weighted module grade and marks it validated, compensated or failed.
3. A semester deliberation combines the module grades; a level deliberation combines the semesters.
4. Students who pass are automatically enrolled in the next step of their program.

---

## Configuration

Every setting comes from an environment variable with a sensible default. In Docker they are set in `docker-compose.yml` and can be overridden in `.env`.

| Variable | Default (Docker) | Purpose |
| --- | --- | --- |
| `APP_PORT` | `8080` | Host port of the web app |
| `APP_URL` | `http://localhost:8080` | Public URL, used in links inside emails |
| `DB_NAME`, `DB_USER`, `DB_PASSWORD` | `deliberation` | MySQL database and credentials |
| `DB_ROOT_PASSWORD` | `root` | MySQL root password |
| `DB_PORT` | `3306` | Host port of MySQL |
| `MAIL_UI_PORT` | `8025` | Host port of the Mailpit inbox |
| `ADMIN_USERNAME`, `ADMIN_PASSWORD` | `admin` / `admin123` | First administrator account |
| `DEMO_DATA` | `true` | Seed sample data into an empty database |

Outside Docker the application reads `DB_URL` (default `jdbc:mysql://localhost:3306/deliberation`), `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD`, `MAIL_SMTP_AUTH` and `MAIL_SMTP_STARTTLS`. See `src/main/resources/application.properties`.

To send real emails, point `MAIL_HOST` and friends at your SMTP server instead of Mailpit.

---

## Local development without Docker

Requirements: JDK 11, Maven 3.8+, a MySQL 8 server, and optionally Mailpit or another SMTP server on port 1025.

```bash
# start only the database and the mail catcher in Docker
docker compose up -d db mail

# run the app from source
DEMO_DATA=true mvn spring-boot:run
```

Build the executable archive with `mvn package`; run it with `java -jar target/*.war`. The archive is a WAR because JSP pages are only supported in WAR packaging, but it starts on its own like a JAR.

### Importing enrollments from Excel

**Enrollment > Import from Excel** accepts an `.xlsx` file with one row per student and these columns: academic year (`2026/2027`), Massar code, first name, last name, program name, scholarship (`1` or `0`). Each row must match an existing online registration. A sample file is served at `/samples/administrative-enrollment-sample.xlsx`; it enrolls the two pending demo registrations.

---

## Project structure

```
src/main/java/com/ziad
├── controllers/      HTTP endpoints, one per area (admin, professor, student, deliberation, grades)
├── services/         business logic, including Algorithm (deliberation rules)
├── models/           JPA entities: Student, Program, Level, Semester, CourseModule, Element, grades...
├── repositories/     Spring Data repositories
├── security/         Spring Security configuration and role-based redirects
├── utilities/        PDF and Excel export, email templates
├── DemoDataSeeder    sample data for DEMO_DATA=true
└── CountryInitializer  country list loaded at startup

src/main/webapp/WEB-INF/jsp
├── common/           shared head, sidebar, top bar and scripts of the app shell
├── layout.jsp        the shell used by every signed-in page
├── admin/ Program/ Module/ Professor/ ...   pages per area
├── professor_space/  professor pages
└── studentSpace/     student pages

src/main/resources/static
├── css/app.css       the design system (fonts, colors, components)
└── js/app.js         navigation, mobile menu and small UI helpers
```

### Tech stack

Spring Boot 2.3 (Web, Data JPA, Security, Mail), Java 11, JSP with JSTL and template inheritance, MySQL 8, OpenPDF, Apache POI, Docker Compose with Mailpit.

### Roles

Spring Security roles are `ADMIN`, `PROF`, `MODULE_HEAD`, `PROGRAM_HEAD` and `STUDENT`. After sign-in each role is sent to its own space (`/admin`, `/professor`, `/student`), and URLs of other spaces return a 403 page.

---

## Upgrading from an older version

Code, database tables and URLs were renamed from French to English (for example `etudiant` became `student` and `filiere` became `program`). An existing database from an older version does not match the new schema. Start from an empty database (`docker compose down -v`) or migrate the data by hand.

---

## Background

This application started as a 4-month project during my second year of the Computer Engineering cycle. It replaced an earlier, incomplete deliberation tool started by fellow students during the 2019-2020 academic year: after testing it against the project specification, I rebuilt it with a new design, starting from use case and class diagrams, and began coding on April 7, 2020. The goals were to give the Bachelor program's administration proper tools for daily work, to automate grade calculation and deliberation, and to give students and professors a direct way to reach their grades and documents.

Thanks to my professors and mentors for their guidance, and to my fellow students for their collaboration throughout the project.
