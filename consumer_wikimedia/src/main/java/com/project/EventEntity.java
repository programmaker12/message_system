package com.project;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "wikimedia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_data", columnDefinition = "LONGTEXT", nullable = false)
    private String eventData;
}
