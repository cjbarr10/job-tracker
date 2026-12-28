package com.cjbarr.jobtracker.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "job_application")
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    // The logged-in user who owns this row. Always set by the service, never trusted from the form or JSON.
    @Column(name = "username")
    private String username;

    @NotNull(message = "is required")
    @Size(min = 1, max = 100, message = "must be 1 to 100 characters")
    @Column(name = "company")
    private String company;

    @NotNull(message = "is required")
    @Size(min = 1, max = 100, message = "must be 1 to 100 characters")
    @Column(name = "job_title")
    private String jobTitle;

    // Keep in sync with "statuses" in application.properties.
    @NotNull(message = "is required")
    @Pattern(regexp = "Saved|Applied|Interviewing|Offer|Rejected", message = "is not a valid status")
    @Column(name = "status")
    private String status;

    // Stored as text like 2026-12-26, which is what an HTML date input sends.
    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "must look like 2026-12-26")
    @Column(name = "date_applied")
    private String dateApplied;

    // Requiring http(s) stops someone saving a "javascript:" link that would run when clicked.
    @Pattern(regexp = "^https?://.*", message = "must start with http:// or https://")
    @Size(max = 500, message = "must be 500 characters or less")
    @Column(name = "job_link")
    private String jobLink;

    @Size(max = 1000, message = "must be 1000 characters or less")
    @Column(name = "notes")
    private String notes;

    public JobApplication() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDateApplied() {
        return dateApplied;
    }

    public void setDateApplied(String dateApplied) {
        this.dateApplied = dateApplied;
    }

    public String getJobLink() {
        return jobLink;
    }

    public void setJobLink(String jobLink) {
        this.jobLink = jobLink;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
