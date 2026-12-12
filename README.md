<p align="center">
  <img src="src/main/resources/static/images/umi-logo.png" alt="Moulay Ismail University" width="200">
</p>

<h1 align="center">Deliberation</h1>

<p align="center">
  Grade management and deliberation for the Bachelor programs of Moulay Ismail University, Meknes.<br>
  From online registration to the final transcript, in one web application.
</p>

<p align="center">
  <a href="#quick-start">Quick start</a> ·
  <a href="#demo-accounts">Demo accounts</a> ·
  <a href="#what-each-role-can-do">Features</a> ·
  <a href="#how-a-deliberation-works">Deliberation</a> ·
  <a href="#configuration">Configuration</a> ·
  <a href="#development">Development</a> ·
  <a href="#tests">Tests</a>
</p>

![Administrator dashboard](docs/screenshots/03-admin-dashboard.png)

## Why it exists

At the end of every semester a faculty has to turn thousands of exam grades into decisions: which modules a student validated, which ones were compensated, who goes to the retake session, who moves on to the next year. Done in spreadsheets, that takes weeks and errors slip in.

Deliberation does it in a few clicks. Professors enter grades, the application applies the coefficients and validation rules of each module, semester and level, and the administration downloads the official results as PDF or Excel. Students follow their grades and download their transcript and enrollment certificate themselves.

## Quick start

All you need is Docker with Compose v2. Java, Maven, MySQL and a mail catcher all run in containers.

```bash
git clone https://github.com/DerZiad/Deliberation.git
cd Deliberation
docker compose up -d --build
```

The first build downloads the Maven dependencies and takes a few minutes. The app is ready when `docker compose logs -f app` prints `Started DeliberationNewVersionApplication`.

| Service | Address |
| --- | --- |
| Application | http://localhost:8080 |
| Mailpit, the inbox that catches every email the app sends | http://localhost:8025 |
| MySQL | `localhost:3306`, database and user `deliberation`, password `deliberation` |

`docker compose down` stops everything. `docker compose down -v` also deletes the database, so the next start begins with fresh sample data.

> **Port 8080 already taken?** Copy `.env.example` to `.env`, set `APP_PORT=8088` and `APP_URL=http://localhost:8088`, and run `docker compose up -d` again.

## Demo accounts

On first start the application creates the administrator account. With `DEMO_DATA=true`, the Docker default, it also fills an empty database with a small but complete data set: two institutions, three programs (Computer Science, Applied Mathematics, Software Engineering) with their levels and semesters, modules and elements, four professors and eight student registrations. Six students are enrolled in Computer Science, and their Semester 1 grades are already entered and deliberated, so every results page has something to show.

| Role | Username | Password | Space |
| --- | --- | --- | --- |
| Administrator | `admin` | `admin123` | `/admin` |
| Professor, head of the Computer Science program | `alice.martin@deliberation.local` | `martin` | `/professor` |
| Professor | `michael.lee@deliberation.local` | `lee` | `/professor` |
| Student | `emma.wilson@student.local` | `wilson` | `/student/view` |

Demo passwords are the person's last name in lowercase. For a real deployment set `DEMO_DATA=false` and choose a strong `ADMIN_PASSWORD`.

## What each role can do

<table>
<tr>
<td width="50%" valign="top">

### Administration

- Set up the academic structure: institutions, programs, levels, semesters, modules and their elements.
- Manage professors and name the head of each module and program.
- Review online registrations, enroll students one by one or import a whole intake from Excel, and handle pedagogical enrollment.
- Correct any grade, run deliberations at every level and export the results.
- Follow every change in the activity log.

</td>
<td width="50%" valign="top">

![Programs](docs/screenshots/04-programs.png)

</td>
</tr>
<tr>
<td width="50%" valign="top">

![Professor dashboard](docs/screenshots/07-professor-dashboard.png)

</td>
<td width="50%" valign="top">

### Professors

- See the elements they teach and the students enrolled in each one.
- Download the grade sheet and enter grades for the regular and retake sessions.
- **Module heads** set the coefficients of their module's elements and deliberate the module.
- **Program heads** set module coefficients and validation grades, and deliberate the semesters and levels of their program.

</td>
</tr>
<tr>
<td width="50%" valign="top">

### Students

- Register online from the public page and confirm by email.
- See their module grades for each semester once they have been deliberated.
- Download their grade transcript and their enrollment certificate as PDF.

</td>
<td width="50%" valign="top">

![Student grades](docs/screenshots/08-student-grades.png)

</td>
</tr>
</table>

Everyone can change their username and password from **Account settings**.

## How a deliberation works

```
 element grades ──► module ──► semester ──► level ──► next year
 (regular, retake)   (weighted by element coefficients, then module coefficients)
```

1. **Grades.** Professors enter the element grades of the regular session, and later of the retake session.
2. **Module.** The module grade is the weighted average of its elements. The module is *validated* when it reaches its validation grade, otherwise the student goes to the retake session.
3. **Semester.** Semester deliberation combines the module grades. A module below the bar can still be *compensated* when the semester average is high enough.
4. **Level.** Level deliberation combines the two semesters of a year.
5. **Next step.** Students who pass are enrolled automatically in the next semester or level of their program. Every result can be downloaded as a PDF report or an Excel sheet.

![Deliberation by element](docs/screenshots/06-deliberation.png)

## Importing a class from Excel

**Enrollment › Import from Excel** takes an `.xlsx` file with one row per student and these columns:

| Academic year | Massar code | First name | Last name | Program | Scholarship |
| --- | --- | --- | --- | --- | --- |
| `2026/2027` | `M130070000` | Sophia | White | Computer Science | `1` |

Each row must match an existing online registration. A ready-made sample that enrolls the two pending demo registrations is served at `/samples/administrative-enrollment-sample.xlsx`.

## Configuration

Every setting comes from an environment variable with a sensible default. With Docker, set them in `.env` (see `.env.example`).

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

Running outside Docker, the application also reads `DB_URL` (default `jdbc:mysql://localhost:3306/deliberation`), `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD`, `MAIL_SMTP_AUTH` and `MAIL_SMTP_STARTTLS`. To send real emails, point them at your SMTP server instead of Mailpit.

## Development

You need JDK 11, Maven 3.8 or later, and Docker for the database.

```bash
# database and mail catcher in Docker, application from source
docker compose up -d db mail
DEMO_DATA=true mvn spring-boot:run
```

`mvn package` builds `target/*.war`, which starts on its own with `java -jar`. It is a WAR because Spring Boot only serves JSP pages from WAR packaging.

### Project layout

```
src/main/java/com/ziad
├── controllers/        one controller per area: admin, professor, student, deliberation, grades
├── services/           business rules, including the deliberation algorithm
├── models/             JPA entities: Student, Program, Level, Semester, Module, Element, grades
├── repositories/       Spring Data repositories
├── security/           Spring Security setup and the redirect to each role's space
├── advices/            turns expected errors into friendly error pages
├── utilities/          PDF and Excel exports, email templates
└── DemoDataSeeder      sample data for DEMO_DATA=true

src/main/webapp/WEB-INF/jsp
├── common/             the app shell: head, sidebar, top bar, scripts
├── layout.jsp          layout shared by every signed-in page
├── admin/, Program/, Module/, Professor/ ...   administration pages
├── professor_space/    professor pages
└── studentSpace/       student pages

src/main/resources/static
├── css/app.css         design system: UMI colors, type, components
├── js/app.js           active navigation, mobile menu, small helpers
└── images/             UMI logo and favicon
```

### Built with

Spring Boot 2.3 (Web, Data JPA, Security, Mail) on Java 11, server-rendered JSP with JSTL, MySQL 8, OpenPDF for the PDF reports, Apache POI for Excel, and Docker Compose with Mailpit.

The interface uses the colors of Moulay Ismail University: its blue `#00799a`, orange `#f59331` and gold `#f6ce1a`, with the Geist typeface.

### Roles and access

Spring Security roles are `ADMIN`, `PROF`, `MODULE_HEAD`, `PROGRAM_HEAD` and `STUDENT`. After signing in, each role lands in its own space (`/admin`, `/professor`, `/student`). Opening a page of another space shows an access denied page, and signed-out visitors are sent to the sign-in page.

## Tests

The backend has 96 automated tests. Most of them run against a real MySQL database, filled with the same demo data you get in Docker. One command runs all of them, with nothing to install but Docker:

```bash
docker compose --profile test run --rm tests
```

It starts a throwaway MySQL that lives in memory, runs `mvn test` in a Maven container, and leaves your demo database alone. The first run downloads the dependencies; later runs take about a minute.

| Suite | What it checks |
| --- | --- |
| `GradingRulesTest` | The grading rules on their own: weighted element grades, validation thresholds, absences, the retake session keeping the best grade, module and semester results (validated, compensated, failed). |
| `DeliberationPipelineIT` | The deliberations the demo data runs end to end: one grade per student and module, module grades weighted by element coefficients, semester grades weighted by module coefficients, and the order rules (no double deliberation, no semester before its modules). |
| `ElementDeliberationIT` | Deliberating an element from an uploaded Excel grade sheet: computed grades, retake and absent students, duplicate deliberations, missing or unknown students. |
| `EnrollmentImportIT` | Enrolling a class from Excel with the sample file: accounts and enrollments created, a second import refused row by row, unknown rows reported while the rest is imported. |
| `SecurityIT` | Sign-in for every role, wrong passwords, signed-out visitors, and who may open which space. |
| `PagesIT` | Every page of the administration, professor and student spaces answers, with the data its view needs. |
| `StudentSpaceIT` | What a student sees: her deliberated grades, and the transcript and certificate PDFs with her name, modules and semester grade. |

To run them from your IDE or with a local Maven (JDK 11), start the test database on port 3307 and point the tests at it:

```bash
docker compose --profile test up -d test-db mail
DB_URL="jdbc:mysql://localhost:3307/deliberation_test?allowPublicKeyRetrieval=true&useSSL=false" mvn test
```

## Troubleshooting

| Problem | Fix |
| --- | --- |
| `port is already allocated` on start | Change `APP_PORT`, `DB_PORT` or `MAIL_UI_PORT` in `.env`. |
| Links in emails point to the wrong address | Set `APP_URL` to the address you open in the browser. |
| Tables or columns don't match after an upgrade | Code, tables and URLs were renamed from French to English. Start from an empty database with `docker compose down -v`, or migrate the data by hand. |

## Background

This application started as a 4-month project during my second year of the Computer Engineering cycle. It replaced an earlier, incomplete deliberation tool started by fellow students during the 2019-2020 academic year: after testing it against the project specification, I rebuilt it with a new design, starting from use case and class diagrams, and began coding on April 7, 2020. The goals were to give the Bachelor program's administration proper tools for daily work, to automate grade calculation and deliberation, and to give students and professors a direct way to reach their grades and documents.

Thanks to my professors and mentors for their guidance, and to my fellow students for their collaboration throughout the project.
