//This class simply stores the information for one candidate.

package com.example.onlinevotingsystem;

public class Candidate {

    private int candidateId;
    private String candidateName;
    private String party;
    private String position;
    private String manifesto;
    private String photoPath;

    public Candidate(int candidateId,
                     String candidateName,
                     String party,
                     String position,
                     String manifesto,
                     String photoPath) {

        this.candidateId = candidateId;
        this.candidateName = candidateName;
        this.party = party;
        this.position = position;
        this.manifesto = manifesto;
        this.photoPath = photoPath;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public String getParty() {
        return party;
    }

    public String getPosition() {
        return position;
    }

    public String getManifesto() {
        return manifesto;
    }

    public String getPhotoPath() {
        return photoPath;
    }
}