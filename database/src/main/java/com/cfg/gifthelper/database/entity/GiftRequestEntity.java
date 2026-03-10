package com.cfg.gifthelper.database.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "gift_requests")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class GiftRequestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String recipient;

    @Column(nullable = false)
    private String occasion;

    @Column(nullable = false)
    private Integer budget;

    private LocalDateTime createdAt;

    private String notes;

}
