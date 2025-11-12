-- ========================================
-- DATABASE: SIMS (Student Innovation Management System)
-- Optimized SQL Schema + Cascading Deletes + Sample Data
-- ========================================

CREATE DATABASE IF NOT EXISTS SIMS;
USE SIMS;

-- ========================================
-- 1. USERS & AUTHENTICATION TABLES
-- ========================================

CREATE TABLE Roles (
    role_id INT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(50) UNIQUE NOT NULL,
    description TEXT
);

CREATE TABLE Users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    email VARCHAR(100),
    role_id INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (role_id) REFERENCES Roles(role_id)
        ON DELETE SET NULL
);
CREATE INDEX idx_users_role_id ON Users(role_id);

CREATE TABLE UserProfiles (
    profile_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    phone VARCHAR(20),
    bio TEXT,
    profile_picture VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES Users(user_id)
        ON DELETE CASCADE
);
CREATE INDEX idx_userprofiles_user_id ON UserProfiles(user_id);

-- ========================================
-- 2. STUDENTS, TEAMS, PROJECTS
-- ========================================

CREATE TABLE Students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    student_number VARCHAR(30) UNIQUE,
    course VARCHAR(100),
    year_of_study INT,
    FOREIGN KEY (user_id) REFERENCES Users(user_id)
        ON DELETE CASCADE
);
CREATE INDEX idx_students_user_id ON Students(user_id);

CREATE TABLE Tracks (
    track_id INT AUTO_INCREMENT PRIMARY KEY,
    track_name VARCHAR(100) UNIQUE NOT NULL,
    description TEXT
);

CREATE TABLE Teams (
    team_id INT AUTO_INCREMENT PRIMARY KEY,
    team_name VARCHAR(100) UNIQUE NOT NULL,
    track_id INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (track_id) REFERENCES Tracks(track_id)
        ON DELETE SET NULL
);

CREATE TABLE TeamMembers (
    member_id INT AUTO_INCREMENT PRIMARY KEY,
    team_id INT NOT NULL,
    student_id INT NOT NULL,
    role_in_team VARCHAR(100),
    FOREIGN KEY (team_id) REFERENCES Teams(team_id)
        ON DELETE CASCADE,
    FOREIGN KEY (student_id) REFERENCES Students(student_id)
        ON DELETE CASCADE
);
CREATE INDEX idx_teammembers_team_id ON TeamMembers(team_id);
CREATE INDEX idx_teammembers_student_id ON TeamMembers(student_id);

CREATE TABLE Project (
    project_id INT AUTO_INCREMENT PRIMARY KEY,
    team_id INT,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    track_id INT,
    submission_date DATE,
    FOREIGN KEY (team_id) REFERENCES Teams(team_id)
        ON DELETE CASCADE,
    FOREIGN KEY (track_id) REFERENCES Tracks(track_id)
        ON DELETE SET NULL
);
CREATE INDEX idx_project_team_id ON Project(team_id);

CREATE TABLE ProjectUploads (
    upload_id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT NOT NULL,
    file_path VARCHAR(255) NOT NULL,
    upload_type VARCHAR(50),
    uploaded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (project_id) REFERENCES Project(project_id)
        ON DELETE CASCADE
);
CREATE INDEX idx_projectuploads_project_id ON ProjectUploads(project_id);

-- ========================================
-- 3. EVENTS, SPONSORS, WORKSHOPS
-- ========================================

CREATE TABLE Events (
    event_id INT AUTO_INCREMENT PRIMARY KEY,
    event_name VARCHAR(100) NOT NULL,
    event_date DATE,
    location VARCHAR(150),
    description TEXT,
    track_id INT,
    FOREIGN KEY (track_id) REFERENCES Tracks(track_id)
        ON DELETE SET NULL
);
CREATE INDEX idx_events_track_id ON Events(track_id);

CREATE TABLE Workshops (
    workshop_id INT AUTO_INCREMENT PRIMARY KEY,
    event_id INT,
    workshop_name VARCHAR(100),
    facilitator VARCHAR(100),
    date DATE,
    location VARCHAR(100),
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
        ON DELETE CASCADE
);
CREATE INDEX idx_workshops_event_id ON Workshops(event_id);

CREATE TABLE Sponsors (
    sponsor_id INT AUTO_INCREMENT PRIMARY KEY,
    sponsor_name VARCHAR(100),
    contact_person VARCHAR(100),
    contact_email VARCHAR(100),
    phone VARCHAR(50)
);

CREATE TABLE EventSponsorships (
    sponsorship_id INT AUTO_INCREMENT PRIMARY KEY,
    event_id INT,
    sponsor_id INT,
    amount DECIMAL(12,2),
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
        ON DELETE CASCADE,
    FOREIGN KEY (sponsor_id) REFERENCES Sponsors(sponsor_id)
        ON DELETE CASCADE
);
CREATE INDEX idx_eventsponsorships_event_id ON EventSponsorships(event_id);
CREATE INDEX idx_eventsponsorships_sponsor_id ON EventSponsorships(sponsor_id);

-- ========================================
-- 4. SCORING & EVALUATION
-- ========================================

CREATE TABLE JudgeRoles (
    judge_role_id INT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(100),
    description TEXT
);

CREATE TABLE Criteria (
    criteria_id INT AUTO_INCREMENT PRIMARY KEY,
    criteria_name VARCHAR(100),
    max_score INT
);

CREATE TABLE Scores (
    score_id INT AUTO_INCREMENT PRIMARY KEY,
    project_id INT,
    judge_id INT,
    criteria_id INT,
    score_value DECIMAL(5,2),
    comments TEXT,
    FOREIGN KEY (project_id) REFERENCES Project(project_id)
        ON DELETE CASCADE,
    FOREIGN KEY (criteria_id) REFERENCES Criteria(criteria_id)
        ON DELETE SET NULL
);
CREATE INDEX idx_scores_project_id ON Scores(project_id);

-- ========================================
-- 5. CERTIFICATES, FEEDBACK, AUDIT LOGS
-- ========================================

CREATE TABLE Certificates (
    certificate_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    event_id INT,
    issue_date DATE,
    file_path VARCHAR(255),
    FOREIGN KEY (user_id) REFERENCES Users(user_id)
        ON DELETE CASCADE,
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
        ON DELETE CASCADE
);
CREATE INDEX idx_certificates_user_id ON Certificates(user_id);
CREATE INDEX idx_certificates_event_id ON Certificates(event_id);

CREATE TABLE Feedback (
    feedback_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    event_id INT,
    message TEXT,
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES Users(user_id)
        ON DELETE CASCADE,
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
        ON DELETE CASCADE
);
CREATE INDEX idx_feedback_user_id ON Feedback(user_id);
CREATE INDEX idx_feedback_event_id ON Feedback(event_id);

CREATE TABLE AuditLogs (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    action VARCHAR(255),
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    ip_address VARCHAR(45),
    FOREIGN KEY (user_id) REFERENCES Users(user_id)
        ON DELETE SET NULL
);
CREATE INDEX idx_auditlogs_user_id ON AuditLogs(user_id);

-- ========================================
-- 6. SAMPLE DATA INSERTS
-- ========================================

-- Roles
INSERT INTO Roles (role_name, description)
VALUES ('Admin', 'System Administrator'),
       ('Judge', 'Evaluates student projects'),
       ('Student', 'Participant in innovation challenges');

-- Users (replace password_hash with actual hashes later)
INSERT INTO Users (username, password_hash, email, role_id)
VALUES ('admin', 'admin123', 'admin@sims.com', 1),
       ('judge1', 'judge123', 'judge1@sims.com', 2),
       ('student1', 'student123', 'student1@sims.com', 3);

-- Profiles
INSERT INTO UserProfiles (user_id, first_name, last_name, phone, bio)
VALUES (1, 'Peter', 'Admin', '0700000001', 'System Administrator'),
       (2, 'Jane', 'Judge', '0700000002', 'Judge in innovation challenge'),
       (3, 'John', 'Student', '0700000003', 'Computer Science student');

-- Students
INSERT INTO Students (user_id, student_number, course, year_of_study)
VALUES (3, 'BCS2025/001', 'BSc Computer Science', 2);

-- Tracks
INSERT INTO Tracks (track_name, description)
VALUES ('Technology for Economic Growth', 'Projects driving sustainable economic transformation.');

-- Teams
INSERT INTO Teams (team_name, track_id)
VALUES ('Innovators Hub', 1);

-- TeamMembers
INSERT INTO TeamMembers (team_id, student_id, role_in_team)
VALUES (1, 1, 'Leader');

-- Project
INSERT INTO Project (team_id, title, description, track_id, submission_date)
VALUES (1, 'Smart Agro System', 'IoT-based smart irrigation monitoring system.', 1, CURDATE());

-- ProjectUploads
INSERT INTO ProjectUploads (project_id, file_path, upload_type)
VALUES (1, '/uploads/smart_agro.zip', 'zip');

-- Event
INSERT INTO Events (event_name, event_date, location, description, track_id)
VALUES ('NIC 2025', '2025-09-12', 'Ntare School Main Hall', 'Innovation Challenge focusing on Economic Growth', 1);

-- Workshop
INSERT INTO Workshops (event_id, workshop_name, facilitator, date, location)
VALUES (1, 'Innovation Bootcamp', 'Peter Amanya', '2025-09-10', 'Ntare School Lab');

-- Sponsor
INSERT INTO Sponsors (sponsor_name, contact_person, contact_email, phone)
VALUES ('TechGrow Ltd', 'Mary Atwooki', 'mary@techgrow.com', '0700111222');

-- Event Sponsorship
INSERT INTO EventSponsorships (event_id, sponsor_id, amount)
VALUES (1, 1, 2500000.00);

-- JudgeRoles & Criteria
INSERT INTO JudgeRoles (role_name, description)
VALUES ('Lead Judge', 'Oversees all evaluation activities');

INSERT INTO Criteria (criteria_name, max_score)
VALUES ('Innovation', 10),
       ('Impact', 10),
       ('Feasibility', 10);

-- Scores
INSERT INTO Scores (project_id, judge_id, criteria_id, score_value, comments)
VALUES (1, 2, 1, 9.5, 'Highly innovative'),
       (1, 2, 2, 8.0, 'Good potential impact'),
       (1, 2, 3, 8.5, 'Feasible project');

-- Certificates
INSERT INTO Certificates (user_id, event_id, issue_date, file_path)
VALUES (3, 1, CURDATE(), '/certificates/student1_certificate.pdf');

-- Feedback
INSERT INTO Feedback (user_id, event_id, message)
VALUES (3, 1, 'The event was very inspiring!');

-- Audit Logs
INSERT INTO AuditLogs (user_id, action, ip_address)
VALUES (1, 'Created initial SIMS database structure', '127.0.0.1');
