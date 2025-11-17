package com.egovernance.epalika.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name="citizen_profiles")
@Builder
public class CitizenProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private String fatherName;
    private String motherName;
    private String nid;
    private LocalDate birthDate;
    private String address;
//    private Long wardId;
    private String photoPath;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn
    private User user;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn
    private Ward ward;
}
