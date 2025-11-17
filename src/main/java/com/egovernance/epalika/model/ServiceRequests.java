package com.egovernance.epalika.model;

import com.egovernance.epalika.dto.UserDTO;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@Table
public class ServiceRequests {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private String title;
    private String description;
    private String status="PENDING";
    private Long assignedTo;
    private Long wardId;
    private String remarks;
    @CreationTimestamp
    private LocalDateTime createdDate;
    @CreationTimestamp
    private LocalDateTime updatedDate;

    @ManyToOne
    @JoinColumn
    private User requester;

//    @ManyToOne(fetch = FetchType.LAZY)
//    private Ward ward;

//    @OneToMany(cascade = CascadeType.ALL)
//    private ServiceRequestFiles serviceRequestFiles;

}
