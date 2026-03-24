package com.projects.chatApp.service;

import com.projects.chatApp.dto.UserDto;
import com.projects.chatApp.models.User;
import com.projects.chatApp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class UserService {
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    UserRepository userRepository;

    public User createUser(UserDto userDto){
        User userfromDb = userRepository.findByUsername(userDto.getUsername());
        if (userfromDb!=null){
            throw new RuntimeException("User already exists");
        }
        User user = new User();
        user.setUsername(userDto.getUsername());
        user.setUserPublicKey(userDto.getUserPublicKey());
        return userRepository.save(user);
    }
    public User getUser(String username){
        User byUsername = userRepository.findByUsername(username);
        if (Objects.isNull(byUsername)){
            throw new RuntimeException("User does not exists! create a new user");
        }
        return byUsername;
    }
    public List<User> getAllUser(){
       return userRepository.findAll();
    }

    public User updateUserPublicKey(UserDto userDto){
        User userfromDb = userRepository.findByUsername(userDto.getUsername());
        userfromDb.setUserPublicKey(userDto.getUserPublicKey());
        return userRepository.save(userfromDb);
    }
}
