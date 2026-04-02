package com.example.clothes.model;

import jakarta.persistence.*;

@Entity
@Table(name ="custommer")
public class Custommer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="custom_id")
    private Integer custom_id;

    @Column(name="admin_id")
    private Integer admin_id;

    @Column(name = "custom_name")
    private String custom_name;

    @Column(name = "custom_number")
    private String custom_number;

    @Column(name = "custom_password")
    private String custom_password;

    public Integer getAdmin_id() {
        return admin_id;
    }

    public void setAdmin_id(Integer admin_id) {
        this.admin_id = admin_id;
    }

    public Integer getCustom_id() {
        return custom_id;
    }

    public void setCustom_id(Integer custom_id) {
        this.custom_id = custom_id;
    }

    public String getCustom_name() {
        return custom_name;
    }

    public void setCustom_name(String custom_name) {
        this.custom_name = custom_name;
    }

    public String getCustom_number() {
        return custom_number;
    }

    public void setCustom_number(String custom_number) {
        this.custom_number = custom_number;
    }

    public String getCustom_password() {
        return custom_password;
    }

    public void setCustom_password(String custom_password) {
        this.custom_password = custom_password;
    }
}
