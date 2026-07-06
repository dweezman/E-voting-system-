package com.example.onlinevotingsystem;

import java.time.LocalDateTime;

public class Election {

    private int electionId;
    private String electionName;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private String status;

    public Election(int electionId,
                    String electionName,
                    LocalDateTime startDateTime,
                    LocalDateTime endDateTime,
                    String status) {

        this.electionId = electionId;
        this.electionName = electionName;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.status = status;
    }

    public int getElectionId() {
        return electionId;
    }

    public String getElectionName() {
        return electionName;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public String getStatus() {
        return status;
    }

}