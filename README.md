# Hibernate

A Spring Boot application demonstrating Hibernate ORM implementation with student and certificate management functionality.

## Overview

This project showcases a one-to-many relationship between Student and Certificate entities using Hibernate ORM. It includes various database operations using HQL (Hibernate Query Language), Criteria API, and standard CRUD operations.

## Features

- **Entity Relationship Management**: One-to-many bidirectional relationship between Student and Certificate
- **CRUD Operations**: Complete Create, Read, Update, and Delete functionality for students
- **Multiple Query Methods**:
  - HQL (Hibernate Query Language) queries
  - Criteria API for type-safe queries
  - Pagination support
- **Cascade Operations**: Automatic certificate management when student records are modified
- **Transaction Management**: Proper transaction handling with rollback support

## Technologies Used

- Java
- Spring Boot
- Hibernate ORM
- Jakarta Persistence API (JPA)
- Maven

## Project Structure

```
com.hibernate/
├── entities/
│   ├── Student.java          # Student entity with OneToMany relationship
│   └── Certificate.java      # Certificate entity with ManyToOne relationship
├── util/
│   └── HibernateUtil.java    # SessionFactory configuration
├── StudentService.java       # Service layer with business logic
└── HibernateApplication.java # Main application class
```

## Entity Details

### Student Entity
- `studentId`: Auto-generated primary key
- `name`: Student name (unique, max 100 chars)
- `college`: College name (unique, max 400 chars)
- `phone`: Contact number
- `active`: Active status flag
- `about`: Detailed description (LOB)
- `certificates`: List of associated certificates (EAGER fetch)

### Certificate Entity
- `certificate`: Auto-generated primary key
- `title`: Certificate title
- `about`: Certificate description (LOB)
- `link`: Certificate URL/link
- `student`: Associated student (ManyToOne)

## Available Operations

### StudentService Methods

1. **saveStudent(Student student)** - Persist a new student
2. **getById(long studentId)** - Retrieve student by ID
3. **updateStudent(long studentId, Student student)** - Update existing student
4. **deleteStudent(long studentId)** - Delete student and associated certificates
5. **getAllStudentsHQL()** - Get all students using HQL
6. **getStudentByNameHQL(String name)** - Find student by name using HQL
7. **getStudentsByCollegeCriteria(String college)** - Get students by college using Criteria API
8. **getStudentWithPagination(int pageNo, int pageSize)** - Retrieve paginated student list

## Configuration

Ensure you have a `hibernate.cfg.xml` file in your resources directory with proper database configuration:

```xml
<!-- Add your database configuration -->
- Database connection URL
- Username and password
- Dialect
- Show SQL (optional)
- hbm2ddl.auto setting
```

## Usage Example

```java
// Create a new student
Student student = new Student();
student.setName("Samrat Ingale");
student.setCollege("vppcoe");
student.setPhone("8165784595");
student.setAbout("This is my first project, i used hibernate");

// Create certificates
Certificate certificate = new Certificate();
certificate.setTitle("Java Certification");
certificate.setAbout("This is Java certification From Vppcoe");
certificate.setLink("https//javacertificate");
certificate.setStudent(student);

// Add certificates to student
student.getCertificates().add(certificate);

// Save using service
StudentService service = new StudentService();
service.saveStudent(student);
```

## Database Schema

The application creates two tables:
- `Student` - Main student information
- `Student_certificate` - Certificate information with foreign key to Student

## Key Features Demonstrated

- **Bidirectional Mapping**: Both entities maintain references to each other
- **Cascade Operations**: `CascadeType.ALL` ensures certificates are managed with students
- **Orphan Removal**: Certificates are automatically deleted when removed from student's list
- **Lazy vs Eager Loading**: EAGER fetch type for certificates
- **Transaction Management**: Proper begin, commit, and rollback handling
- **Resource Management**: Try-with-resources for automatic session closing

## Getting Started

1. Clone the repository
2. Configure your database settings in `hibernate.cfg.xml`
3. Update `pom.xml` with required dependencies
4. Run `HibernateApplication.java` as a Spring Boot application
5. Use `StudentService` methods for CRUD operations

## Notes

- The application uses Jakarta Persistence API (formerly javax.persistence)
- SessionFactory is created as a singleton in HibernateUtil
- All database operations are wrapped in try-catch blocks with proper exception handling
- Transactions are rolled back in case of errors
