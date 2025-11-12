-- ========================================
-- SIMS - FULL QUERY SCRIPT
-- CRUD + Utility Queries
-- ========================================

-- ========================================
-- 1. ROLES
-- ========================================

-- Insert Role
INSERT INTO Roles (role_name, description) VALUES (?, ?);

-- Update Role
UPDATE Roles SET role_name = ?, description = ? WHERE role_id = ?;

-- Delete Role
DELETE FROM Roles WHERE role_id = ?;

-- Get All Roles
SELECT * FROM Roles;

-- ========================================
-- 2. USERS
-- ========================================

-- Insert User
INSERT INTO Users (username, password_hash, email, role_id) VALUES (?, ?, ?, ?);

-- Update User
UPDATE Users SET username = ?, password_hash = ?, email = ?, role_id = ? WHERE user_id = ?;

-- Delete User
DELETE FROM Users WHERE user_id = ?;

-- Get User by ID
SELECT * FROM Users WHERE user_id = ?;

-- Get User by Username (login)
SELECT u.*, r.role_name 
FROM Users u 
INNER JOIN Roles r ON u.role_id = r.role_id
WHERE u.username = ?;

-- ========================================
-- 3. USERPROFILES
-- ========================================

-- Insert
INSERT INTO UserProfiles (user_id, first_name, last_name, phone, bio, profile_picture) VALUES (?, ?, ?, ?, ?, ?);

-- Update
UPDATE UserProfiles SET first_name = ?, last_name = ?, phone = ?, bio = ?, profile_picture = ? WHERE profile_id = ?;

-- Delete
DELETE FROM UserProfiles WHERE profile_id = ?;

-- Get Profile by User
SELECT * FROM UserProfiles WHERE user_id = ?;

-- ========================================
-- 4. STUDENTS
-- ========================================

-- Insert
INSERT INTO Students (user_id, student_number, course, year_of_study) VALUES (?, ?, ?, ?);

-- Update
UPDATE Students SET student_number = ?, course = ?, year_of_study = ? WHERE student_id = ?;

-- Delete
DELETE FROM Students WHERE student_id = ?;

-- Get Student by ID
SELECT * FROM Students WHERE student_id = ?;

-- Get Student by User ID
SELECT * FROM Students WHERE user_id = ?;

-- ========================================
-- 5. TRACKS
-- ========================================

-- Insert
INSERT INTO Tracks (track_name, description) VALUES (?, ?);

-- Update
UPDATE Tracks SET track_name = ?, description = ? WHERE track_id = ?;

-- Delete
DELETE FROM Tracks WHERE track_id = ?;

-- Get All Tracks
SELECT * FROM Tracks;

-- ========================================
-- 6. TEAMS
-- ========================================

-- Insert
INSERT INTO Teams (team_name, track_id) VALUES (?, ?);

-- Update
UPDATE Teams SET team_name = ?, track_id = ? WHERE team_id = ?;

-- Delete
DELETE FROM Teams WHERE team_id = ?;

-- Get Team by ID
SELECT * FROM Teams WHERE team_id = ?;

-- Get Teams by Track
SELECT * FROM Teams WHERE track_id = ?;

-- TeamMembers

-- Insert
INSERT INTO TeamMembers (team_id, student_id, role_in_team) VALUES (?, ?, ?);

-- Update
UPDATE TeamMembers SET role_in_team = ? WHERE member_id = ?;

-- Delete
DELETE FROM TeamMembers WHERE member_id = ?;

-- Get Members of a Team
SELECT tm.*, up.first_name, up.last_name 
FROM TeamMembers tm
INNER JOIN Students s ON tm.student_id = s.student_id
INNER JOIN UserProfiles up ON s.user_id = up.user_id
WHERE tm.team_id = ?;

-- ========================================
-- 7. PROJECTS
-- ========================================

-- Insert
INSERT INTO Project (team_id, title, description, track_id, submission_date) VALUES (?, ?, ?, ?, ?);

-- Update
UPDATE Project SET title = ?, description = ?, track_id = ?, submission_date = ? WHERE project_id = ?;

-- Delete
DELETE FROM Project WHERE project_id = ?;

-- Get Project by ID
SELECT * FROM Project WHERE project_id = ?;

-- Get Projects by Team
SELECT * FROM Project WHERE team_id = ?;

-- ProjectUploads

-- Insert
INSERT INTO ProjectUploads (project_id, file_path, upload_type) VALUES (?, ?, ?);

-- Delete
DELETE FROM ProjectUploads WHERE upload_id = ?;

-- Get Uploads for Project
SELECT * FROM ProjectUploads WHERE project_id = ?;

-- ========================================
-- 8. EVENTS & WORKSHOPS
-- ========================================

-- Events

INSERT INTO Events (event_name, event_date, location, description, track_id) VALUES (?, ?, ?, ?, ?);

UPDATE Events SET event_name = ?, event_date = ?, location = ?, description = ?, track_id = ? WHERE event_id = ?;

DELETE FROM Events WHERE event_id = ?;

SELECT * FROM Events;
SELECT * FROM Events WHERE track_id = ?;
SELECT * FROM Events WHERE event_id = ?;

-- Workshops

INSERT INTO Workshops (event_id, workshop_name, facilitator, date, location) VALUES (?, ?, ?, ?, ?);

UPDATE Workshops SET workshop_name = ?, facilitator = ?, date = ?, location = ? WHERE workshop_id = ?;

DELETE FROM Workshops WHERE workshop_id = ?;

SELECT * FROM Workshops WHERE event_id = ?;
SELECT * FROM Workshops WHERE workshop_id = ?;

-- ========================================
-- 9. SPONSORS & SPONSORSHIPS
-- ========================================

-- Sponsors

INSERT INTO Sponsors (sponsor_name, contact_person, contact_email, phone) VALUES (?, ?, ?, ?);

UPDATE Sponsors SET sponsor_name = ?, contact_person = ?, contact_email = ?, phone = ? WHERE sponsor_id = ?;

DELETE FROM Sponsors WHERE sponsor_id = ?;

SELECT * FROM Sponsors;

-- Event Sponsorships

INSERT INTO EventSponsorships (event_id, sponsor_id, amount) VALUES (?, ?, ?);

UPDATE EventSponsorships SET amount = ? WHERE sponsorship_id = ?;

DELETE FROM EventSponsorships WHERE sponsorship_id = ?;

SELECT * FROM EventSponsorships WHERE event_id = ?;
SELECT * FROM EventSponsorships WHERE sponsor_id = ?;

-- ========================================
-- 10. SCORING & EVALUATION
-- ========================================

-- Criteria
INSERT INTO Criteria (criteria_name, max_score) VALUES (?, ?);
UPDATE Criteria SET criteria_name = ?, max_score = ? WHERE criteria_id = ?;
DELETE FROM Criteria WHERE criteria_id = ?;
SELECT * FROM Criteria;

-- JudgeRoles
INSERT INTO JudgeRoles (role_name, description) VALUES (?, ?);
UPDATE JudgeRoles SET role_name = ?, description = ? WHERE judge_role_id = ?;
DELETE FROM JudgeRoles WHERE judge_role_id = ?;
SELECT * FROM JudgeRoles;

-- Scores
INSERT INTO Scores (project_id, judge_id, criteria_id, score_value, comments) VALUES (?, ?, ?, ?, ?);
UPDATE Scores SET score_value = ?, comments = ? WHERE score_id = ?;
DELETE FROM Scores WHERE score_id = ?;
SELECT * FROM Scores WHERE project_id = ?;
SELECT * FROM Scores WHERE judge_id = ?;
SELECT * FROM Scores WHERE project_id = ? AND criteria_id = ?;

-- ========================================
-- 11. CERTIFICATES, FEEDBACK, AUDIT LOGS
-- ========================================

-- Certificates
INSERT INTO Certificates (user_id, event_id, issue_date, file_path) VALUES (?, ?, ?, ?);
UPDATE Certificates SET issue_date = ?, file_path = ? WHERE certificate_id = ?;
DELETE FROM Certificates WHERE certificate_id = ?;
SELECT * FROM Certificates WHERE user_id = ?;
SELECT * FROM Certificates WHERE event_id = ?;

-- Feedback
INSERT INTO Feedback (user_id, event_id, message) VALUES (?, ?, ?);
UPDATE Feedback SET message = ? WHERE feedback_id = ?;
DELETE FROM Feedback WHERE feedback_id = ?;
SELECT * FROM Feedback WHERE user_id = ?;
SELECT * FROM Feedback WHERE event_id = ?;

-- AuditLogs
INSERT INTO AuditLogs (user_id, action, ip_address) VALUES (?, ?, ?);
SELECT * FROM AuditLogs WHERE user_id = ?;
SELECT * FROM AuditLogs ORDER BY timestamp DESC LIMIT 50;

-- ========================================
-- 12. CERTIFICATE-SPECIFIC QUERIES
-- ========================================

-- Get Certificate Info by Student ID
SELECT 
    u.username,
    up.first_name,
    up.last_name,
    s.student_number,
    s.course,
    s.year_of_study,
    p.title AS project_title,
    p.description AS project_description,
    t.track_name,
    e.event_name,
    e.event_date,
    e.location AS event_location,
    c.issue_date,
    c.file_path AS certificate_file
FROM Certificates c
INNER JOIN Users u ON c.user_id = u.user_id
INNER JOIN UserProfiles up ON u.user_id = up.user_id
INNER JOIN Students s ON u.user_id = s.user_id
LEFT JOIN Project p ON p.team_id = (
    SELECT tm.team_id 
    FROM TeamMembers tm 
    WHERE tm.student_id = s.student_id
    LIMIT 1
)
LEFT JOIN Teams te ON te.team_id = p.team_id
LEFT JOIN Tracks t ON t.track_id = p.track_id
INNER JOIN Events e ON c.event_id = e.event_id
WHERE s.student_id = ?;

-- Get All Students with Certificates for a Particular Event
SELECT 
    u.username,
    up.first_name,
    up.last_name,
    s.student_number,
    s.course,
    s.year_of_study,
    p.title AS project_title,
    t.track_name,
    c.issue_date,
    c.file_path
FROM Certificates c
INNER JOIN Users u ON c.user_id = u.user_id
INNER JOIN UserProfiles up ON u.user_id = up.user_id
INNER JOIN Students s ON u.user_id = s.user_id
LEFT JOIN Project p ON p.team_id = (
    SELECT tm.team_id
    FROM TeamMembers tm
    WHERE tm.student_id = s.student_id
    LIMIT 1
)
LEFT JOIN Teams te ON te.team_id = p.team_id
LEFT JOIN Tracks t ON t.track_id = p.track_id
WHERE c.event_id = ?;

-- Get Score Summary for a Student’s Project
SELECT 
    cr.criteria_name,
    cr.max_score,
    sc.score_value,
    sc.comments
FROM Scores sc
INNER JOIN Criteria cr ON sc.criteria_id = cr.criteria_id
INNER JOIN Project p ON sc.project_id = p.project_id
INNER JOIN TeamMembers tm ON tm.team_id = p.team_id
INNER JOIN Students s ON tm.student_id = s.student_id
WHERE s.student_id = ?;

-- Get Student’s Team Members
SELECT 
    up.first_name,
    up.last_name,
    s.student_number,
    tm.role_in_team
FROM TeamMembers tm
INNER JOIN Students s ON tm.student_id = s.student_id
INNER JOIN UserProfiles up ON s.user_id = up.user_id
WHERE tm.team_id = (
    SELECT tm2.team_id 
    FROM TeamMembers tm2 
    WHERE tm2.student_id = ?
    LIMIT 1
);

-- Get All Certificates Issued Between Two Dates
SELECT 
    c.certificate_id,
    u.username,
    up.first_name,
    up.last_name,
    s.student_number,
    p.title AS project_title,
    e.event_name,
    c.issue_date
FROM Certificates c
INNER JOIN Users u ON c.user_id = u.user_id
INNER JOIN UserProfiles up ON u.user_id = up.user_id
INNER JOIN Students s ON u.user_id = s.user_id
LEFT JOIN Project p ON p.team_id = (
    SELECT tm.team_id 
    FROM TeamMembers tm 
    WHERE tm.student_id = s.student_id
    LIMIT 1
)
INNER JOIN Events e ON c.event_id = e.event_id
WHERE c.issue_date BETWEEN ? AND ?;

-- Get Certificate by Project ID
SELECT 
    c.certificate_id,
    u.username,
    up.first_name,
    up.last_name,
    s.student_number,
    p.title AS project_title,
    t.track_name,
    e.event_name,
    c.issue_date,
    c.file_path
FROM Certificates c
INNER JOIN Users u ON c.user_id = u.user_id
INNER JOIN UserProfiles up ON u.user_id = up.user_id
INNER JOIN Students s ON u.user_id = s.user_id
INNER JOIN Project p ON p.project_id = ?
INNER JOIN Teams te ON te.team_id = p.team_id
INNER JOIN Tracks t ON t.track_id = p.track_id
INNER JOIN Events e ON c.event_id = e.event_id
WHERE te.team_id = p.team_id AND s.student_id IN (
    SELECT student_id FROM TeamMembers WHERE team_id = te.team_id
);
