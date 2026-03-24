package com.projects.chatApp.models;


import jakarta.persistence.*;

@Entity
//@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String username;

    @Column(columnDefinition = "TEXT")
    private String userPublicKey;
//    @OneToOne(cascade = CascadeType.ALL)
//    @JoinColumn(name = "user_public_key_id", referencedColumnName = "id")
//    private UserPublicKey userPublicKey;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUserPublicKey() {
        return userPublicKey;
    }

    public void setUserPublicKey(String userPublicKey) {
        this.userPublicKey = userPublicKey;
    }

    //    public UserPublicKey getUserPublicKey() {
//        return userPublicKey;
//    }
//
//    public void setUserPublicKey(UserPublicKey userPublicKey) {
//        this.userPublicKey = userPublicKey;
//    }
}
