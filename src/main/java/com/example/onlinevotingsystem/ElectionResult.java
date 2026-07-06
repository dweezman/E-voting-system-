package com.example.onlinevotingsystem;

public class ElectionResult {

    private String position;
    private String candidateName;
    private String party;
    private int votes;

    public ElectionResult(String position,
                          String candidateName,
                          String party,
                          int votes) {

        this.position = position;
        this.candidateName = candidateName;
        this.party = party;
        this.votes = votes;
    }

    public String getPosition() {
        return position;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public String getParty() {
        return party;
    }

    public int getVotes() {
        return votes;
    }
}