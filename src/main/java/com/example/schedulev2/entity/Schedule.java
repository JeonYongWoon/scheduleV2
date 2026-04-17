package com.example.schedulev2.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "schedules")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String title;
    private String content;
    private String email;
    private String address;

    public User(String name, String email, String address){
        this.name =name;
        this.email= email;
        this.address=address;
    }

    public void update(String name, String email, String address){
        this.name =name;
        this.email= email;
        this.address=address;
    }
}
