package com.egovernance.epalika.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="service_request_files")
@Builder
public class ServiceRequestFiles {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    private String filePath;
    private String originalFileName;
    @CreatedDate
    private LocalDateTime createdDate;
    @CreatedBy
    private LocalDateTime modifiedDate;
    @OneToOne
    private ServiceRequests serviceRequests;

}
