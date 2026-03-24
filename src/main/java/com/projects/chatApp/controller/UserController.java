package com.projects.chatApp.controller;

import com.projects.chatApp.dto.UserDto;
import com.projects.chatApp.models.User;
import com.projects.chatApp.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    UserService userService;

    @PostMapping
    public User addUser(@RequestBody UserDto userDto){
        return userService.createUser(userDto);
    }

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{username}")
    public User getUser(@PathVariable String username){
        return userService.getUser(username);
    }
    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUser();
    }

    @PutMapping("/{username}")
    public User updateUserPublicKey(@RequestBody UserDto userDto){
        return userService.updateUserPublicKey(userDto);
    }


}
