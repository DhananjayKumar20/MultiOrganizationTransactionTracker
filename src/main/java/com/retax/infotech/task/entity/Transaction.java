package com.retax.infotech.task.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private Double amount;
    private String item;
    private String party;

    private LocalDateTime date;

    @ManyToOne
    @JoinColumn(name = "organization_id")
    private Organization organization;

    @PrePersist
    public void prePersist() {
        if (this.date == null) this.date = LocalDateTime.now();
    }
}
