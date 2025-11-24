# Resume System - Job Vacancy Management

A web-based system for managing job vacancies and resume submissions, with separate interfaces for Administrators and regular Users.

## Features

### Admin Features
- Create, edit, and delete job vacancies
- View all applications for each vacancy
- Download and view applicant resumes (PDF)
- Update application status (Pending, Reviewed, Accepted, Rejected)

### User Features
- Register and login to the system
- Upload PDF resume
- Browse available job vacancies
- Apply for job vacancies
- View application status
- Track all submitted applications

## Technology Stack

- **Backend**: Spring Boot 4.0.0
- **Database**: H2 (in-memory database)
- **Security**: Spring Security with role-based access control
- **Frontend**: Thymeleaf templates with Bootstrap 5
- **File Storage**: Local file system for PDF resumes

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Installation

1. Clone the repository or navigate to the project directory
2. Build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

4. Access the application at: `http://localhost:8080`

### Default Admin Account

On first startup, a default admin account is automatically created:
- **Username**: `admin`
- **Password**: `admin123`

**Important**: Change the default admin password after first login!

## Usage Guide

### For Administrators

1. **Login** with admin credentials
2. **Create Job Vacancies**:
   - Click "Create New Vacancy" on the admin dashboard
   - Fill in job title, company, location, description, and requirements
   - Click "Create Vacancy"

3. **View Applications**:
   - Click "View Applications" on any vacancy card
   - See all applicants with their details
   - Download resumes by clicking "View Resume"
   - Update application status using the dropdown menu

4. **Manage Vacancies**:
   - Edit vacancy details or deactivate/activate vacancies
   - Delete vacancies if needed

### For Regular Users

1. **Register**:
   - Click "Register" on the login page
   - Fill in your details (Full Name, Username, Email, Password)
   - Click "Register"

2. **Upload Resume**:
   - After login, go to your dashboard
   - Click "Upload Resume (PDF)"
   - Select a PDF file (max 10MB)
   - Click "Upload Resume"

3. **Browse Vacancies**:
   - Click "Browse Vacancies" or "Vacancies" in the navigation
   - View all available job positions
   - Click "View Details" to see full job description

4. **Apply for Jobs**:
   - Open a job vacancy details page
   - Optionally add a cover letter
   - Click "Submit Application"
   - Track your application status on your dashboard

## Project Structure

```
src/main/java/matheus/zenere/sistemadecadastrodecurriculos/
├── config/
│   ├── SecurityConfig.java          # Spring Security configuration
│   └── DataInitializer.java         # Creates default admin user
├── controller/
│   ├── AdminController.java         # Admin endpoints
│   ├── AuthController.java          # Registration endpoint
│   ├── HomeController.java          # Home and dashboard routing
│   └── UserController.java          # User endpoints
├── model/
│   ├── Application.java             # Application entity
│   ├── ApplicationStatus.java       # Application status enum
│   ├── JobVacancy.java              # Job vacancy entity
│   ├── Resume.java                  # Resume entity
│   ├── Role.java                    # User role enum
│   └── User.java                    # User entity
├── repository/
│   ├── ApplicationRepository.java   # Application data access
│   ├── JobVacancyRepository.java   # Job vacancy data access
│   ├── ResumeRepository.java        # Resume data access
│   └── UserRepository.java          # User data access
└── service/
    ├── ApplicationService.java      # Application business logic
    ├── FileStorageService.java      # File upload/download handling
    ├── JobVacancyService.java       # Job vacancy business logic
    ├── ResumeService.java           # Resume business logic
    └── UserService.java             # User and authentication logic
```

## Configuration

### Database
The application uses H2 in-memory database by default. Database console is available at:
`http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

### File Storage
Uploaded resumes are stored in the `uploads/resumes` directory (created automatically).

To change the upload directory, modify `file.upload-dir` in `application.properties`.

### Security
- Role-based access control (ADMIN and USER roles)
- Password encryption using BCrypt
- Session-based authentication

## API Endpoints

### Public Endpoints
- `GET /` - Redirects to dashboard
- `GET /login` - Login page
- `GET /register` - Registration page
- `POST /register` - User registration

### User Endpoints (requires USER or ADMIN role)
- `GET /user/dashboard` - User dashboard
- `GET /user/vacancies` - List all active vacancies
- `GET /user/vacancies/{id}` - View vacancy details
- `POST /user/vacancies/{id}/apply` - Apply for a vacancy
- `GET /user/resume/upload` - Upload resume page
- `POST /user/resume/upload` - Upload resume file

### Admin Endpoints (requires ADMIN role)
- `GET /admin/dashboard` - Admin dashboard
- `GET /admin/vacancies/new` - Create vacancy form
- `POST /admin/vacancies` - Create new vacancy
- `GET /admin/vacancies/{id}/edit` - Edit vacancy form
- `POST /admin/vacancies/{id}` - Update vacancy
- `POST /admin/vacancies/{id}/delete` - Delete vacancy
- `GET /admin/vacancies/{id}/applications` - View applications
- `GET /admin/applications/{id}/resume` - Download resume
- `POST /admin/applications/{id}/status` - Update application status

## Development Notes

- The application uses Spring Boot DevTools for hot reloading
- H2 database is reset on each application restart
- File uploads are limited to 10MB
- Only PDF files are accepted for resume uploads

## Future Enhancements

Potential improvements:
- Email notifications for application status changes
- Resume parsing and keyword extraction
- Advanced search and filtering for vacancies
- User profile management
- Application history and analytics
- Multi-file resume support
- Integration with external job boards

## License

This project is created for educational purposes.

## Support

For issues or questions, please check the Spring Boot documentation or create an issue in the repository.

