package com.example.onlinevotingsystem;

public class Voter {

    private String voterId;
    private String fullName;
    private String gender;
    private String dateOfBirth;
    private String phoneNumber;
    private String email;
    private String photoPath;
    private boolean hasVoted;
    private String registrationDate;

    public Voter(String voterId,
                 String fullName,
                 String gender,
                 String dateOfBirth,
                 String phoneNumber,
                 String email,
                 String photoPath,
                 boolean hasVoted,
                 String registrationDate) {

        this.voterId = voterId;
        this.fullName = fullName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.photoPath = photoPath;
        this.hasVoted = hasVoted;
        this.registrationDate = registrationDate;
    }

    public String getVoterId() {
        return voterId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getGender() {
        return gender;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public boolean isHasVoted() {
        return hasVoted;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }
}