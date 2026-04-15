package org.darthyk.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "outbox_event")
@Getter
@Setter
public class OutboxEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String payload;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    private Integer status;

    public EventStatus getStatus() {
        return EventStatus.fromValue(status);
    }

    public void setStatus(EventStatus eventStatus) {
        this.status = eventStatus.getValue();
    }

    @Getter
    public enum EventStatus {
        CREATED(1),
        PUBLISHED(2);

        private final int value;

        EventStatus(int value) {
            this.value = value;
        }

        public static EventStatus fromValue(int value) {
            for (EventStatus status : values()) {
                if (status.value == value) {
                    return status;
                }
            }
            throw  new IllegalArgumentException("Unknown EventStatus value: " + value);
        }
    }
}
