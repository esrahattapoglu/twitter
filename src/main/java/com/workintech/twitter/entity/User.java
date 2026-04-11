package com.workintech.twitter.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name="users", schema="twitter")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(of="id")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;;

    @NotNull
    @NotBlank
    @NotEmpty
    @Size(max = 50)
    @Column(unique = true)
    private String username;

    @NotNull
    @NotBlank
    @NotEmpty
    @Email
    @Size(max =100)
    @Column(unique = true)
    private String email;

    @NotNull
    @NotBlank
    @NotEmpty
    @Size(max = 255)
    private String password;

    @Column(name ="created_at")
    private LocalDateTime createdAt;

    // bir kullanicinin birden fazla rolu olabilir
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_role",
            schema = "twitter",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();



    @OneToMany(mappedBy ="user", cascade = CascadeType.ALL)
    @ToString.Exclude
    private List<Tweet> tweets = new ArrayList<>();

    @OneToMany(mappedBy ="user", cascade = CascadeType.ALL)
    @ToString.Exclude
    private List<Comment> comments = new ArrayList<>();

    @OneToMany(mappedBy ="user", cascade = CascadeType.ALL)
    @ToString.Exclude
    private List<Like> likes = new ArrayList<>();

    @OneToMany(mappedBy ="user", cascade = CascadeType.ALL)
    @ToString.Exclude
    private List<Retweet> retweets = new ArrayList<>();

    // add-remove metodları

    public void addTweet(Tweet tweet) {
        this.tweets.add(tweet);
    }

    public void removeTweet(Tweet tweet) {
        this.tweets.remove(tweet);
    }

    public void addComment(Comment comment) {
        this.comments.add(comment);
    }

    public void removeComment(Comment comment) {
        this.comments.remove(comment);
    }

    public void addLike(Like like) {
        this.likes.add(like);
    }

    public void removeLike(Like like) {
        this.likes.remove(like);
    }

    public void addRetweet(Retweet retweet) {
        this.retweets.add(retweet);
    }

    public void removeRetweet(Retweet retweet) {
        this.retweets.remove(retweet);
    }


    @Override
    public Set<Role> getAuthorities() {
        return roles;
    }

    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isEnabled() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }

}