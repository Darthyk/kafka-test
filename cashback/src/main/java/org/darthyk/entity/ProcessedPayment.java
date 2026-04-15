package org.darthyk.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "processed_payment")
@Getter
@Setter
public class ProcessedPayment {
    @Id
    private UUID id;
    private String payload;
}
