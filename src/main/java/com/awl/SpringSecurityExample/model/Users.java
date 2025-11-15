package com.awl.SpringSecurityExample.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // the table name in PostgreSQL
public class Users {

    // ✅ Primary key (required)
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "usename")  // match your actual DB column
    private String username;

    @Column(name = "password")  // make sure this matches
    private String password;

    @Column(name = "role")  // make sure this exists in DB
    private String role;

    // ✅ Default constructor (required by JPA)
    public Users() {}

    // ✅ Parameterized constructor (optional)
    public Users(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // ✅ Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
