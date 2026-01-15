package tech.auth.springsecurity.model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity @Table(name = "tb_tweet")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Tweet {
    
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "tweet_id")
    private Integer tweetId;

    @ManyToOne
    @JoinColumn(name = "user", nullable = false)
    private User user;

    @Column(name = "content", nullable = false)
    private String content;

    @Column(name = "creation_time_stamp")
    private Instant creationTimeStamp;
}
