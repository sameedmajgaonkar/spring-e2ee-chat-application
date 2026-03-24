package com.projects.chatApp.dto;

//@Data
public class UserDto {
    private Integer id;

    private String username;
    private String userPublicKey;

//    private UserPublicKey userPublicKey;
//
//    public UserPublicKey getUserPublicKey() {
//        return userPublicKey;
//    }
//
//    public void setUserPublicKey(UserPublicKey userPublicKey) {
//        this.userPublicKey = userPublicKey;
//    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUserPublicKey() {
        return userPublicKey;
    }

    public void setUserPublicKey(String userPublicKey) {
        this.userPublicKey = userPublicKey;
    }
}
