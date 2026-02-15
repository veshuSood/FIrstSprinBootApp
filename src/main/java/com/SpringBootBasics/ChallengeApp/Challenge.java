package com.SpringBootBasics.ChallengeApp;

public class Challenge {
    public Challenge(String description, Long id, String month) {
        this.description = description;
        this.id = id;
        this.month = month;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    private Long id;
    private String month;
    private String description;
}
