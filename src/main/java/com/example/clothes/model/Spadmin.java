package com.example.clothes.model;

import jakarta.persistence.*;

@Entity
@Table(name ="superadmin")
public class Spadmin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="spadmin_id")
    private Integer spadmin_id;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    public Integer getSpadmin_id() {
        return spadmin_id;
    }

    public void setSpadmin_id(Integer spadmin_id) {
        this.spadmin_id = spadmin_id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    

}