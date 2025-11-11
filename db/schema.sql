-- ============================================================================
-- Uganda University Student Income-Generating Projects Database Schema
-- Database Management System for tracking student entrepreneurial activities
-- Universities: Makerere University, MUST, and others
-- ============================================================================

CREATE DATABASE IF NOT EXISTS uganda_projects_db;
USE uganda_projects_db;

-- ============================================================================
-- TABLE: users
-- Stores authentication information for all system users
-- ============================================================================
CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL COMMENT 'SHA-256 + Base64 encoded',
    full_name VARCHAR(100) NOT NULL,
    role ENUM('admin', 'student', 'mentor') DEFAULT 'student',
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_username (username),
    INDEX idx_email (email),
    INDEX idx_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='System users for authentication';

-- ============================================================================
-- TABLE: students
-- Stores student-specific information linked to users
-- ============================================================================
CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    student_number VARCHAR(20) UNIQUE NOT NULL COMMENT 'University student ID',
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    university VARCHAR(100) NOT NULL COMMENT 'Makerere, MUST, etc.',
    department VARCHAR(100),
    course VARCHAR(100),
    year_of_study INT CHECK (year_of_study BETWEEN 1 AND 7),
    phone_number VARCHAR(20),
    registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_student_number (student_number),
    INDEX idx_university (university),
    INDEX idx_department (department)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Student information';

-- ============================================================================
-- TABLE: mentors
-- Stores mentor/advisor information
-- ============================================================================
CREATE TABLE IF NOT EXISTS mentors (
    mentor_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    specialization VARCHAR(100) COMMENT 'Business, Tech, Agriculture, etc.',
    organization VARCHAR(100) COMMENT 'University or external organization',
    phone_number VARCHAR(20),
    active_projects_count INT DEFAULT 0,
    registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    INDEX idx_specialization (specialization)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Mentors guiding student projects';

-- ============================================================================
-- TABLE: projects
-- Stores student income-generating project information
-- ============================================================================
CREATE TABLE IF NOT EXISTS projects (
    project_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    project_name VARCHAR(200) NOT NULL,
    description TEXT,
    project_type VARCHAR(50) COMMENT 'Business, Freelance, Agriculture, Tech, Crafts',
    initial_capital DECIMAL(12, 2) DEFAULT 0.00 COMMENT 'Starting capital in UGX',
    current_revenue DECIMAL(12, 2) DEFAULT 0.00 COMMENT 'Current revenue in UGX',
    status ENUM('planning', 'active', 'paused', 'completed', 'discontinued') DEFAULT 'planning',
    start_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    mentor_id INT NULL COMMENT 'Optional mentor assignment',
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (mentor_id) REFERENCES mentors(mentor_id) ON DELETE SET NULL,
    INDEX idx_student (student_id),
    INDEX idx_status (status),
    INDEX idx_project_type (project_type),
    INDEX idx_mentor (mentor_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Student income-generating projects';

-- ============================================================================
-- TABLE: income_reports
-- Stores periodic financial reports for projects
-- ============================================================================
CREATE TABLE IF NOT EXISTS income_reports (
    report_id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT NOT NULL,
    report_period VARCHAR(50) NOT NULL COMMENT 'e.g., January 2025, Q1 2025',
    total_revenue DECIMAL(12, 2) NOT NULL DEFAULT 0.00,
    total_expenses DECIMAL(12, 2) NOT NULL DEFAULT 0.00,
    net_income DECIMAL(12, 2) GENERATED ALWAYS AS (total_revenue - total_expenses) STORED,
    notes TEXT,
    report_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_verified BOOLEAN DEFAULT FALSE,
    verified_by INT NULL COMMENT 'Admin/Mentor user ID who verified',
    FOREIGN KEY (project_id) REFERENCES projects(project_id) ON DELETE CASCADE,
    FOREIGN KEY (verified_by) REFERENCES users(user_id) ON DELETE SET NULL,
    INDEX idx_project (project_id),
    INDEX idx_period (report_period),
    INDEX idx_verified (is_verified)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Project financial reports';

-- ============================================================================
-- DEFAULT DATA: Admin User
-- Username: admin, Password: admin123 (hashed with SHA-256)
-- ============================================================================
INSERT INTO users (username, email, password_hash, full_name, role) 
VALUES ('admin', 'admin@ugandaprojects.ug', 'jGl25bVBBBW96Qi9Te4V37Fnqchz/Eu4qB9vKrRIqRg=', 'System Administrator', 'admin')
ON DUPLICATE KEY UPDATE username = username;

-- ============================================================================
-- SAMPLE DATA: Example Students from Makerere and MUST
-- ============================================================================
INSERT INTO users (username, email, password_hash, full_name, role) VALUES
('jmugisha', 'j.mugisha@students.mak.ac.ug', 'jGl25bVBBBW96Qi9Te4V37Fnqchz/Eu4qB9vKrRIqRg=', 'James Mugisha', 'student'),
('snamukasa', 's.namukasa@students.must.ac.ug', 'jGl25bVBBBW96Qi9Te4V37Fnqchz/Eu4qB9vKrRIqRg=', 'Sarah Namukasa', 'student'),
('dokoth', 'd.okoth@students.mak.ac.ug', 'jGl25bVBBBW96Qi9Te4V37Fnqchz/Eu4qB9vKrRIqRg=', 'David Okoth', 'student')
ON DUPLICATE KEY UPDATE username = username;

INSERT INTO students (user_id, student_number, full_name, email, university, department, course, year_of_study, phone_number) VALUES
(2, '19/U/2547/PS', 'James Mugisha', 'j.mugisha@students.mak.ac.ug', 'Makerere University', 'Computer Science', 'BSc Computer Science', 3, '+256700123456'),
(3, '20/U/3891/EVS', 'Sarah Namukasa', 's.namukasa@students.must.ac.ug', 'Mbarara University of Science and Technology', 'Business', 'BCom Business Administration', 2, '+256755234567'),
(4, '18/U/1234/EVS', 'David Okoth', 'd.okoth@students.mak.ac.ug', 'Makerere University', 'Agriculture', 'BSc Agriculture', 4, '+256782345678')
ON DUPLICATE KEY UPDATE student_number = student_number;

-- ============================================================================
-- SAMPLE DATA: Example Mentors
-- ============================================================================
INSERT INTO users (username, email, password_hash, full_name, role) VALUES
('pkabanda', 'p.kabanda@mak.ac.ug', 'jGl25bVBBBW96Qi9Te4V37Fnqchz/Eu4qB9vKrRIqRg=', 'Dr. Peter Kabanda', 'mentor'),
('rnakato', 'r.nakato@must.ac.ug', 'jGl25bVBBBW96Qi9Te4V37Fnqchz/Eu4qB9vKrRIqRg=', 'Ms. Ruth Nakato', 'mentor')
ON DUPLICATE KEY UPDATE username = username;

INSERT INTO mentors (user_id, full_name, email, specialization, organization, phone_number) VALUES
(5, 'Dr. Peter Kabanda', 'p.kabanda@mak.ac.ug', 'Technology & Innovation', 'Makerere University', '+256701987654'),
(6, 'Ms. Ruth Nakato', 'r.nakato@must.ac.ug', 'Business Development', 'MUST', '+256752876543')
ON DUPLICATE KEY UPDATE email = email;

-- ============================================================================
-- SAMPLE DATA: Example Projects
-- ============================================================================
INSERT INTO projects (student_id, project_name, description, project_type, initial_capital, current_revenue, status, mentor_id) VALUES
(1, 'Campus Mobile App Development', 'Developing mobile apps for local businesses in Kampala', 'Tech', 500000.00, 2500000.00, 'active', 1),
(2, 'Fashion Design & Tailoring', 'Custom clothing design and tailoring service for students', 'Business', 300000.00, 800000.00, 'active', 2),
(3, 'Urban Farming Initiative', 'Growing vegetables on campus for sale to local restaurants', 'Agriculture', 200000.00, 600000.00, 'active', NULL);

-- ============================================================================
-- SAMPLE DATA: Example Income Reports
-- ============================================================================
INSERT INTO income_reports (project_id, report_period, total_revenue, total_expenses, notes, is_verified) VALUES
(1, 'January 2025', 500000.00, 150000.00, 'Completed 2 mobile app projects for local shops', TRUE),
(2, 'January 2025', 200000.00, 80000.00, 'Sold 15 custom outfits to students', TRUE),
(3, 'January 2025', 150000.00, 50000.00, 'Sold vegetables to 3 restaurants', FALSE);

-- ============================================================================
-- VIEWS: Useful reporting views
-- ============================================================================

-- View: Active projects with student and mentor information
CREATE OR REPLACE VIEW v_active_projects AS
SELECT 
    p.project_id,
    p.project_name,
    p.project_type,
    p.status,
    p.initial_capital,
    p.current_revenue,
    s.full_name AS student_name,
    s.university,
    s.student_number,
    m.full_name AS mentor_name,
    m.specialization AS mentor_specialization
FROM projects p
INNER JOIN students s ON p.student_id = s.student_id
LEFT JOIN mentors m ON p.mentor_id = m.mentor_id
WHERE p.status = 'active';

-- View: Student project summary
CREATE OR REPLACE VIEW v_student_project_summary AS
SELECT 
    s.student_id,
    s.full_name,
    s.university,
    COUNT(p.project_id) AS total_projects,
    SUM(CASE WHEN p.status = 'active' THEN 1 ELSE 0 END) AS active_projects,
    SUM(p.current_revenue) AS total_revenue
FROM students s
LEFT JOIN projects p ON s.student_id = p.student_id
GROUP BY s.student_id, s.full_name, s.university;

-- ============================================================================
-- INDEXES for performance optimization
-- ============================================================================
CREATE INDEX idx_projects_dates ON projects(start_date, last_updated);
CREATE INDEX idx_reports_date ON income_reports(report_date);

-- ============================================================================
-- End of schema
-- ============================================================================
