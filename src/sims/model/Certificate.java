package sims.model;

import java.sql.Date;

/**
 * Represents a Certificate in the SIMS system.
 * This is a simple Plain Old Java Object (POJO) to hold certificate data.
 * It is a non-executing data container.
 */
public class Certificate {

    private int certificateId;
    private int userId;
    private int eventId;
    private Date issueDate;
    private String filePath;

    public Certificate() {}

    public Certificate(int userId, int eventId, Date issueDate, String filePath) {
        this.userId = userId;
        this.eventId = eventId;
        this.issueDate = issueDate;
        this.filePath = filePath;
    }

    // Getters and Setters

    public int getCertificateId() {
        return certificateId;
    }

    public void setCertificateId(int certificateId) {
        this.certificateId = certificateId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }
}
