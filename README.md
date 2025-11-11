# SIMS2 - Student Information Management System
**Uganda University Student Income-Generating Projects Database**

A comprehensive Java-based system for tracking and managing student entrepreneurial projects at Ugandan universities (Makerere, MUST, etc.).

**Status**: ✅ Production-Ready | **Version**: 2.0 | **Last Updated**: October 29, 2025

---

## 📋 Table of Contents
- [Quick Start](#quick-start)
- [Overview](#overview)
- [Features](#features)
- [Installation](#installation)
- [Default Credentials](#default-credentials)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [Usage Guide](#usage-guide)
- [Troubleshooting](#troubleshooting)
- [Production Deployment](#production-deployment)
- [Known Issues](#known-issues)

---

## 🚀 Quick Start (5 Minutes)

```bash
# 1. Setup Database
mysql -u root -p < db/schema.sql

# 2. Configure Connection (edit src/util/DBConnection.java)
DB_USER = "root"
DB_PASSWORD = "your_password"

# 3. Build and Run
ant clean jar
java -jar dist/SIMS2.jar

# 4. Login
Username: admin
Password: admin123
```

---

## 🎯 Overview

### Problem Statement
Students at Makerere, MUST, and other Ugandan universities engage in informal income-generating activities to support themselves financially. However:
- **Data is scattered** - No centralized tracking system
- **No mentorship tracking** - Student-mentor relationships are informal
- **No financial reports** - Revenue and performance data is unrecorded
- **No university oversight** - Universities lack visibility into student initiatives

### Solution
This DBMS provides structured tracking, mentorship assignment, financial reporting, and administrative oversight for student entrepreneurial activities.

### Key Objectives
- Track student entrepreneurial projects across universities
- Monitor financial performance (capital, revenue, expenses)
- Assign mentors to guide student projects
- Generate comprehensive PDF reports
- Provide role-based dashboards (Admin, Student, Mentor)

---

## ✨ Features

### 🔐 Authentication & Security
- Login system with username/password authentication
- User registration with validation
- Role-based Access Control (Admin, Student, Mentor)
- Session Management with automatic logout
- Password validation (minimum 4 characters)
- SQL injection prevention using prepared statements

### 👨‍🎓 Student Dashboard
- **Project Management** - Create, edit, delete income-generating projects
- **Project Types** - Business, Tech, Agriculture, Freelance, Crafts, Other
- **Financial Tracking** - Record initial capital and current revenue
- **Certificate Management** - Download tracking
- **Notification Center** - Read/unread status
- **Profile Management** - Update info, change password
- **Project History** - View all submissions

### 👨‍💼 Admin Dashboard
- **System Overview** - Dashboard with key statistics
- **User Management** - Create, edit, deactivate users
- **Project Management** - Review, grade, approve projects
- **Certificate Generation** - Create and manage certificates
- **Notification System** - Send system-wide notifications
- **PDF Report Generation** - System-wide and project-specific reports
- **System Settings** - Configure application

### 👨‍🏫 Mentor Dashboard
- **Project Assignments** - View assigned student projects
- **Profile Management** - Manage mentor information
- **Guidance Tracking** - Track mentorship activities

### 📊 PDF Reporting
- **System Overview Report** - Complete statistics with student listing
- **Projects Report** - All projects with revenue analysis
- **Student Report** - Individual student project summaries
- Professional PDF export using iText library

---

## 🛠️ Technology Stack

| Component | Technology |
|-----------|-----------|
| **Language** | Java SE 17+ |
| **GUI Framework** | Java Swing with NetBeans Form Editor |
| **Database** | MySQL 8.0+ |
| **JDBC Driver** | MySQL Connector/J 9.4.0 |
| **PDF Generation** | iText 5.5.5 |
| **Build System** | Apache Ant |
| **Architecture** | MVC with DAO pattern |
| **IDE** | NetBeans (recommended) |

---

## 📦 Installation

### Prerequisites
- Java JDK 17+ installed
- MySQL Server 8.0+ running
- Apache Ant (or NetBeans IDE)

### Step 1: Install Java
```bash
# Check version
java -version

# Ubuntu/Debian
sudo apt install openjdk-17-jdk

# macOS
brew install openjdk@17
```

### Step 2: Install MySQL
```bash
# Ubuntu/Debian
sudo apt install mysql-server
sudo systemctl start mysql

# macOS
brew install mysql
brew services start mysql
```

### Step 3: Setup Database
```bash
# Create database and load schema
mysql -u root -p < db/schema.sql

# Verify installation
mysql -u root -p uganda_projects_db -e "SELECT COUNT(*) FROM users;"
# Should show 6 users
```

### Step 4: Configure Application
Edit `src/util/DBConnection.java` (lines 13-15):
```java
private static final String DB_USER = "root";
private static final String DB_PASSWORD = "your_password";
```

### Step 5: Build
```bash
cd /home/ape/NetBeansProjects/SIMS2
ant clean jar
# Output: dist/SIMS2.jar
```

### Step 6: Run
```bash
# Command line
java -jar dist/SIMS2.jar

# Or in NetBeans
Right-click project → Run (F6)
```

---

## 🔑 Default Credentials

### Admin Account
```
Username: admin
Password: admin123
Email: admin@ugandaprojects.ug
Role: Administrator
```
**Access**: Full system control, all dashboards, reports, settings

### Student Accounts

**James Mugisha** (Makerere - Computer Science)
```
Username: jmugisha
Password: admin123
Email: j.mugisha@students.mak.ac.ug
Student#: 19/U/2547/PS
Project: Campus Mobile App Development (UGX 2,500,000)
```

**Sarah Namukasa** (MUST - Business)
```
Username: snamukasa
Password: admin123
Email: s.namukasa@students.must.ac.ug
Student#: 20/U/3891/EVS
Project: Fashion Design & Tailoring (UGX 800,000)
```

**David Okoth** (Makerere - Agriculture)
```
Username: dokoth
Password: admin123
Email: d.okoth@students.mak.ac.ug
Student#: 18/U/1234/EVS
Project: Urban Farming Initiative (UGX 600,000)
```

### Mentor Accounts

**Dr. Peter Kabanda** (Technology)
```
Username: pkabanda
Password: admin123
Specialization: Technology & Innovation
Organization: Makerere University
```

**Ms. Ruth Nakato** (Business)
```
Username: rnakato
Password: admin123
Specialization: Business Development
Organization: MUST
```

⚠️ **Change all passwords before production deployment!**

---

## 📁 Project Structure

```
SIMS2/
├── src/
│   ├── model/              # Domain models (User, Student, Project)
│   ├── dao/                # Data Access Objects (CRUD operations)
│   ├── view/               # Swing GUI views (Login, Dashboards)
│   ├── util/               # Utilities (DBConnection, SessionManager)
│   ├── report/             # PDF report generation
│   ├── UgandaProjectsApp.java  # Main entry point (newer)
│   ├── SIMS2.java          # Alt entry point (older)
│   └── *Panel.java         # Various UI panels
├── db/
│   └── schema.sql          # Database schema + sample data
├── lib/                    # External JARs (iText, MySQL connector)
├── dist/                   # Built JAR files
├── build/                  # Compiled classes
└── uploads/                # User-uploaded project files
```

### Package Organization
- **model** - Business entities (User, Student, Project, Mentor, IncomeReport)
- **dao** - Database operations (UserDAO, ProjectDAO, etc.)
- **view** - UI dashboards (AdminDashboard, StudentDashboard, etc.)
- **util** - Helper classes (DBConnection, SessionManager, PasswordUtils)
- **report** - PDF generation (ReportGenerator)

---

## ⚙️ Configuration

### Database Settings
```java
// src/util/DBConnection.java
private static final String DB_URL = "jdbc:mysql://localhost:3306/uganda_projects_db";
private static final String DB_USER = "username";
private static final String DB_PASSWORD = "password";
```

### File Upload Settings
- **Max File Size**: 10MB
- **Allowed Types**: PDF, DOC, DOCX, TXT, ZIP, RAR
- **Upload Directory**: `uploads/` (auto-created)

### Security Settings
- **Password Storage**: Plain text (development only - NOT for production)
- **SQL Injection**: Prevented with prepared statements
- **Session Management**: Centralized via SessionManager
- **Input Validation**: Client and server-side

---

## 📖 Usage Guide

### As Student
1. Login with student credentials
2. Navigate to "Add Project" tab
3. Create project (Name, Type, Capital, Description)
4. View "My Projects" to see all submissions
5. Check notifications for updates
6. Manage profile and change password

### As Admin
1. Login as `admin`
2. **Overview** tab - View system statistics
3. **Students** tab - Manage all students
4. **Projects** tab - Review and grade projects
5. **Mentors** tab - View mentor assignments
6. **Reports** tab - Generate PDF reports

### As Mentor
1. Login with mentor credentials
2. View assigned projects
3. Access student information
4. Track mentorship activities

---

## 🔧 Troubleshooting

### Database Connection Failed
```bash
# Check MySQL is running
systemctl status mysql

# Verify database exists
mysql -u root -p -e "SHOW DATABASES LIKE 'uganda_projects_db';"

# Test connection
mysql -u root -p uganda_projects_db -e "SELECT * FROM users LIMIT 1;"

# Restart MySQL
sudo systemctl restart mysql
```

### Cannot Find Main Class
```bash
# Rebuild project
ant clean jar

# Check main class
grep "main.class" nbproject/project.properties
# Should be: main.class=UgandaProjectsApp

# Verify JAR manifest
unzip -p dist/SIMS2.jar META-INF/MANIFEST.MF
```

### Login Fails
```sql
-- Reset admin password
mysql -u root -p uganda_projects_db

UPDATE users 
SET password_hash = 'admin123' 
WHERE username = 'admin';

-- Activate account
UPDATE users SET is_active = TRUE WHERE username = 'admin';
```

### Build Errors
```bash
# Check Java version
java -version  # Should be 17+

# Check JARs exist
ls -l lib/*.jar

# Clean build
ant clean
ant compile
ant jar
```

### PDF Generation Fails
- Verify `lib/itextpdf-5.5.5.jar` exists
- Check write permissions in project directory
- Ensure all iText JARs in classpath
- Check console for specific error messages

---

## 🌐 Production Deployment

### ⚠️ Security Checklist (CRITICAL)

Before deploying to production, you **MUST**:

- [ ] Change ALL default passwords
- [ ] Implement password hashing (bcrypt/Argon2)
- [ ] Use environment variables for credentials
- [ ] Enable SSL/TLS for database connections
- [ ] Add strong password requirements (12+ chars, mixed case, numbers, symbols)
- [ ] Configure firewall rules
- [ ] Enable MySQL audit logging
- [ ] Restrict database user permissions (no DROP, CREATE, ALTER)
- [ ] Implement session timeout (15-30 minutes)
- [ ] Add brute-force protection
- [ ] Enable application logging
- [ ] Set up automated backup strategy

### Production Database Setup
```sql
-- Create dedicated database user
CREATE USER 'sims_app_user'@'localhost' IDENTIFIED BY 'strong_password_here';

-- Grant only necessary permissions
GRANT SELECT, INSERT, UPDATE, DELETE ON uganda_projects_db.* TO 'sims_app_user'@'localhost';

-- DO NOT grant DROP, CREATE, ALTER to application user
FLUSH PRIVILEGES;
```

### Environment Variables
```bash
export DB_URL="jdbc:mysql://production-server:3306/uganda_projects_db?useSSL=true"
export DB_USER="sims_app_user"
export DB_PASSWORD="strong_password_here"

java -jar dist/SIMS2.jar
```

---

## ⚠️ Known Issues

### Missing Package Declarations (18 files)
**Issue**: Files in `src/` root have no package declaration  
**Impact**: Namespace conflicts, code organization issues  
**Recommendation**: Add `package sims2.ui;` to all root-level files

### Duplicate Class Names (2 conflicts)
**Issue**: AdminDashboard and StudentDashboard exist in both `src/` and `src/view/`  
**Current**: Both versions are in use by different entry points  
**Recommendation**: Consolidate to `view/` package (better architecture)

### Unused Components
**Issue**: Some .form files contain unused components (jLabel5 in LOGIN.java)  
**Impact**: Code bloat  
**Recommendation**: Remove unused components from .form and .java files

### Generic Component Names
**Issue**: Many components use generic names (jLabel1, jButton1)  
**Impact**: Reduced code readability  
**Recommendation**: Rename to descriptive names (lblTitle, btnSubmit)

---

## 📊 System Statistics

- **Total Java Files**: 51
- **Swing Forms**: 22 (7 GUI Builder, 15 programmatic)
- **Database Tables**: 8
- **Sample Users**: 6 (1 admin, 3 students, 2 mentors)
- **Sample Projects**: 3
- **Libraries**: 10 JAR files

---

## 🆘 Getting Help

### Quick Diagnostics
```bash
# Check versions
java -version    # Should be 17+
mysql --version  # Should be 8.0+
ant -version

# Test database
mysql -u root -p uganda_projects_db -e "SELECT COUNT(*) FROM users;"

# Test build
ant clean jar

# Check logs
tail -f logs/application.log  # If logging enabled
```

### Common Issues Summary

| Issue | Solution |
|-------|----------|
| Database connection failed | Check MySQL running, verify credentials |
| Cannot find main class | Rebuild: `ant clean jar` |
| Login fails | Reset password in database |
| Build errors | Check Java 17+, verify JARs in lib/ |
| PDF errors | Verify iText JARs in classpath |

---

## 📄 License

This project is for educational purposes.

---

## 👨‍💻 Development Team

**SIMS2 Development Team**  
Student Information Management System v2.0  
Ugandan Universities Income-Generating Projects Database

---

**SIMS2** - Empowering Student Entrepreneurship Through Technology! 🚀
# SIMS
