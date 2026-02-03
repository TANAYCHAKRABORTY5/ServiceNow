package com.learn.jobprofile.entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Struct;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class JobLocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;

    private String city;
    private String state;
    private String country;
}