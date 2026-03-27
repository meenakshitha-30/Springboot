package com.hibernate.crud.dto;

import java.time.LocalDate;

public class OwnerDTO {
    private int id;
    private String firstName;
    private String lastName;
    private Gender gender;
    private String city;
    private String state;
    private String mobilenumber;
    private String emailid;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getMobilenumber() {
        return mobilenumber;
    }

    public void setMobilenumber(String mobilenumber) {
        this.mobilenumber = mobilenumber;
    }

    public String getEmailid() {
        return emailid;
    }

    public void setEmailid(String emailid) {
        this.emailid = emailid;
    }

    public int getPetid() {
        return petid;
    }

    public void setPetid(int petid) {
        this.petid = petid;
    }

    public String getPetliame() {
        return petName;
    }

    public void setPetliame(String petliame) {
        this.petName = petliame;
    }

    public LocalDate getPetBirthDate() {
        return petBirthDate;
    }

    public void setPetBirthDate(LocalDate petBirthDate) {
        this.petBirthDate = petBirthDate;
    }

    public Gender getPetGender() {
        return petGender;
    }

    public void setPetGender(Gender petGender) {
        this.petGender = petGender;
    }

    public PetType getPetType() {
        return petType;
    }

    public void setPetType(PetType petType) {
        this.petType = petType;
    }

    private int petid;
    private String petName;
    private LocalDate petBirthDate;
    private Gender petGender;
    private PetType petType;

    public void setPetName(String petName) {
    }

    public void setMobileNumber(String mobileNumber) {
    }

    public void setEmailId(String emailId) {
    }

    public void setPetId(int petId) {
    }

    public void setGender(com.hibernate.crud.enums.Gender gender) {
    }

    public void setPetGender(com.hibernate.crud.enums.Gender gender) {
    }

    public void setPetType(com.hibernate.crud.enums.PetType petType) {
    }
}
