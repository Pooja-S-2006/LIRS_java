package com.example.localissues.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "issue_reports")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class IssueReport {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 4000)
    private String description;

    @Column(nullable = false)
    private String category;

    private String address;
    private Double lat;
    private Double lng;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_id")
    private User createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to_id")
    private User assignedTo;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    private Instant updatedAt;

    @PrePersist
    void onCreate() { this.createdAt = Instant.now(); this.status = Status.OPEN; }

    @PreUpdate
    void onUpdate() { this.updatedAt = Instant.now(); }

    public enum Status { OPEN, IN_PROGRESS, RESOLVED, REJECTED }
}
