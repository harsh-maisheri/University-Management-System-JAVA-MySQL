# College Admission Portal

An academic Java desktop project for university administration. The source code is organized as a NetBeans/Ant project and includes screens for student and teacher records, examinations, marks, and fee information.

## Technology

- Java
- Swing (desktop interface)
- MySQL
- Apache Ant / NetBeans project files

## Setup

1. Install a JDK and MySQL.
2. Create a local MySQL database named `universitymanagementsystem`.
3. Configure the database connection using the environment variables below.
4. Import the repository into NetBeans as an existing Java/Ant project.
5. Create the database tables expected by the application. A schema or seed-data script is not included in this repository.
6. Run the application's login screen from NetBeans.

Required environment variables:

- `DB_URL` — JDBC URL, for example `jdbc:mysql:///universitymanagementsystem`
- `DB_USER` — local MySQL username
- `DB_PASSWORD` — local MySQL password

Do not commit real credentials. The project is an educational demonstration and should not be used with real student records or deployed as a production admissions system.

## Main areas

- Student and teacher records
- Examination and marks screens
- Fee structure
- Login screen

## Academic context

Created as an academic project. Add the course, term, teammate names, and your specific contribution here before using this repository as a resume sample.

## Known limitations

- The database schema and sample data are not included.
- Authentication and database queries are learning-project code and need security review before any real-world use.
- Add screenshots and a short demo after confirming the application runs with a local database.
