package com.airtribe.learntrack.entity;

public class Student extends Person {

    private static final String NO_EMAIL = "not provided";

    private String batch;
    private boolean active;

    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    // for students who did not give an email
    public Student(int id, String firstName, String lastName, String batch) {
        this(id, firstName, lastName, NO_EMAIL, batch);
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return buildFullName() + " (Batch " + batch + ")";
    }

    @Override
    public String toString() {
        String status = active ? "Active" : "Inactive";
        return "[" + getId() + "] " + getDisplayName()
                + " | Email: " + getEmail()
                + " | " + status;
    }
}
