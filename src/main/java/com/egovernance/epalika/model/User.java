package com.egovernance.epalika.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "user")
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String phone;
    private String username;
    private String email;
    private String password;

    @CreatedDate
    private LocalDateTime createdAt;
    @CreatedDate
    private LocalDateTime updatedAt;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn
    private Role role;//done

    @OneToOne(mappedBy ="user",cascade = CascadeType.ALL)
    private CitizenProfile citizenProfile;//done

    @OneToMany(mappedBy = "requester")
    private List<ServiceRequests> serviceRequests = new ArrayList<>();//done

    @OneToMany(mappedBy = "assignedUser")
    private List<Complaints> complaints= new ArrayList<>();//done

    @OneToMany(mappedBy = "publishedBy")
    private List<Announcements> announcements = new ArrayList<>();//done

}
