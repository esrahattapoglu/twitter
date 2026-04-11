package com.workintech.twitter.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="like", schema="twitter",
        //Aynı kullanıcı aynı tweete sadece 1 kez like atabilir
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "tweet_id"}))

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = "id")
public class Like {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;


    @ManyToOne
    @JoinColumn(name = "tweet_id", nullable = false)
    private Tweet tweet;


}