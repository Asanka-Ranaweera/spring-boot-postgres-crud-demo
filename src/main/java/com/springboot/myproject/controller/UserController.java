package com.springboot.myproject.controller;

import com.springboot.myproject.dto.UserDTO;
import com.springboot.myproject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RequestMapping(value = "api/v1/user")
@RestController

public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/getUser")
    public List<UserDTO> getUser(){
        return userService.getAllUsers();
    }

    @PostMapping("/saveUser")
    public UserDTO saveUser(@RequestBody UserDTO userDTO){
        return userService.saveUser(userDTO);
    }

    @PutMapping("/updateUser")
    public UserDTO updateUser(@RequestBody UserDTO userDTO){
        return userService.updateUser(userDTO);
    }
    @DeleteMapping("/deleteUser")
    public void deleteUser(@RequestBody UserDTO userDTO){
        userService.deleteUser(userDTO);
    }

    @GetMapping("/getUserByUserID/{userId}")
    public UserDTO getUserByUserID(@PathVariable int userId){
        return userService.getUserByUserID(userId);
    }

    @GetMapping("/getUserIdAndAddress/{userId}/{address}")
    public UserDTO getUserIdAndAddress(@PathVariable int userId, @PathVariable String address){
        System.out.println("User ID: " + userId + " Address: " + address);
        return userService.getUserByUserIdAndAddress(userId, address);
    }
}
