package com.shuvora.controller;

import com.shuvora.entity.User;
import com.shuvora.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<User> getUserByJwtToken(@RequestHeader("Authorization") String token) throws Exception {
        User user = userService.findUserByJwtToken(token);
//        return new ResponseEntity<>(user, HttpStatus.OK);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("id/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable Long id) throws Exception {
        userService.deleteUserById(id);
        return ResponseEntity.noContent().build();
    }
}
