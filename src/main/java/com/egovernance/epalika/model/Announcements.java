package com.egovernance.epalika.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name="announcements")
public class Announcements {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String content;
    @OneToOne
    @JoinColumn
    private User publishedBy;
    @CreatedDate
    private LocalDateTime createdAt;
    private Integer isPinned=0;

}
