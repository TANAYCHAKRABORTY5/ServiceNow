package com.learn.jobprofile.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Table(name = "recruiter_profile")
public class RecruiterProfile {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userAccountId;

    @OneToOne
    @JoinColumn(name = "user_account_id")
    @MapsId
    private Users userId;

    private String firstName;
    private String lastName;
    private String city;
    private String state;
    private String country;
    private String company;

    @Column(nullable = true,length = 64)
    private String profilePhoto;

    public RecruiterProfile(Users users) {
        this.userId  = users;
    }

    @Transient
    public String photosImagePath(){
        if(profilePhoto == null) return null;

        return "/photos/recruiter/"+userAccountId+"/"+profilePhoto;
    }
}
