package com.egovernance.epalika.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="complaints")
@Builder
public class Complaints {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String category;
    private String location;
    private Status status=Status.PENDING;
    private LocalDateTime createdDate;
    private LocalDateTime modifiedDate;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn
    private User assignedUser;

//    @ManyToMany
//    private Ward ward;

    @OneToOne(mappedBy = "complaints")
    private ComplaintImages complaintImages;

}

enum Status{
    OPEN,
    PENDING,
    CLOSE
}