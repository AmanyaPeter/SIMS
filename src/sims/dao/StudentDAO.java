package sims.dao;

import sims.util.DatabaseConnection;
import java.sql.SQLException;

/**
 * Data Access Object for Student operations.
 * This class is responsible for all database interactions related to Students.
 * It references queries from queries.sql and is a non-executing, safe class.
 */
public class StudentDAO {

    /**
     * Inserts a new student into the database.
     * This method references the 'Insert' query for Students from queries.sql.
     * @param userId The user ID of the student.
     * @param studentNumber The student's registration number.
     * @param course The student's course.
     * @param yearOfStudy The student's year of study.
     * @return true if the student was created successfully, false otherwise.
     */
    public boolean createStudent(int userId, String studentNumber, String course, int yearOfStudy) {
        // Query ref: queries.sql -> 'Insert' (under STUDENTS)
        String query = "INSERT INTO Students (user_id, student_number, course, year_of_study) VALUES (?, ?, ?, ?)";
        try {
            int result = DatabaseConnection.executeUpdate(query, userId, studentNumber, course, yearOfStudy);
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
