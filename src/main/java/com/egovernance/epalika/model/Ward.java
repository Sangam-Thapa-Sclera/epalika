package com.egovernance.epalika.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table
@Builder
public class Ward {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String officeAddress;
    private String officerName;

    @OneToOne(mappedBy ="ward", cascade = CascadeType.ALL)
    private CitizenProfile citizenProfile;

//    @ManyToMany
//    @JoinTable(
//            name="ward_complaints",
//            joinColumns = @JoinColumn(name="ward_id"),
//            inverseJoinColumns = @JoinColumn(name="complaint_id")
//    )
//    private List<Complaints> complaints= new ArrayList<>();

}
