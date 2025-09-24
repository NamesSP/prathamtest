package com.example.controller;

import com.example.entity.UserPratham;
import com.example.service.UserPrathamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserPrathamController {
    @Autowired
    private UserPrathamService userPrathamService;

    @PostMapping
    public ResponseEntity<UserPratham> addUserSp(@RequestBody UserPratham userSp) {
        return ResponseEntity.ok(userPrathamService.addUserSp(userSp));
    }

    @GetMapping("/{idSp}")
    public ResponseEntity<UserPratham> getUserByIdSp(@PathVariable Long idSp) {
        return userPrathamService.getUserByIdSp(idSp)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}