package com.backend.spring_project.controller;


import com.backend.spring_project.model.User;
import com.backend.spring_project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") // Allow calls from React Native
public class UserController {

    @Autowired
    private UserService userService;

    // Get all users
    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    // Get user by id
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // Create user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    // Upload profile image
    @PostMapping("/{id}/upload")
    public String uploadProfileImage(@PathVariable Long id,
                                     @RequestParam("file") MultipartFile file) throws IOException {
        String folder = "uploads/";
        File dir = new File(folder);
        if (!dir.exists()) dir.mkdirs();

        String filePath = folder + file.getOriginalFilename();
        file.transferTo(new File(filePath));

        User user = userService.getUserById(id);
        user.setProfileImage(filePath);
        userService.saveUser(user);

        return "File uploaded successfully: " + filePath;
    }
}

