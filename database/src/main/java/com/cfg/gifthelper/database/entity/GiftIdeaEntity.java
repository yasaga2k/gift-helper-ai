package com.cfg.gifthelper.database.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "gift_ideas")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GiftIdeaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String idea;

    @ManyToOne
    @JoinColumn(name = "request_id")
    private GiftRequestEntity request;

}
