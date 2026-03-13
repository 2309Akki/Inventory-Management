package com.InternshipProject.backend.Model;

import jakarta.persistence.*;
import lombok.Data;




enum Role {
    USER,
    ADMIN
}

@Entity
@Data
@Table(name = "users")
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique = true)
    private String username;
    private String password;
    private String name;
    @Enumerated(EnumType.STRING)
    private Role role;
}
