package com.egovernance.epalika.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="complaint_images")
public class ComplaintImages {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String filePath;
    private String originalFilename;
    @CreatedDate
    private LocalDateTime uploadedAt;
    @OneToOne
    @JoinColumn
    private Complaints complaints;
}
