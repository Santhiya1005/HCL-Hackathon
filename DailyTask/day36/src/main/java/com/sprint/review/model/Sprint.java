package com.sprint.review.model;

public class Sprint {

    private int sprintNumber;
    private String status;
    private String review;

    public Sprint() {}

    public Sprint(int sprintNumber, String status, String review) {
        this.sprintNumber = sprintNumber;
        this.status = status;
        this.review = review;
    }

    public int getSprintNumber() {
        return sprintNumber;
    }

    public void setSprintNumber(int sprintNumber) {
        this.sprintNumber = sprintNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }
}
