package com.first.project.model;


import org.hibernate.validator.constraints.Length;

import javax.persistence.*;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import java.io.Serializable;

@Entity
@Table(name="student")

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank
    @Length(min = 5, max = 30)
    private String fullName;

    @Min(100)
    @Max(800)
    private Integer psychometricScore;

    @Min(30)
    @Max(100)
    private Double graduationScore;

    @NotBlank
    @Length(min = 10, max = 10)
    private String phone;

    @Length(max = 500)
    private String profilePicture;

    public Student() {
    }

    public Student(String fullName, Integer psychometricScore, Double graduationScore, String phone, String profilePicture) {
        this.fullName = fullName;
        this.psychometricScore = psychometricScore;
        this.graduationScore = graduationScore;
        this.phone = phone;
        this.profilePicture = profilePicture;
    }

    public String getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public Double getGraduationScore() {
        return graduationScore;
    }

    public void setGraduationScore(Double graduationScore) {
        this.graduationScore = graduationScore;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getPsychometricScore() {
        return psychometricScore;
    }

    public void setPsychometricScore(Integer psychometricScore) {
        this.psychometricScore = psychometricScore;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}