package com.eagle.bank.controller;

import com.eagle.bank.entity.Address;
import com.eagle.bank.entity.User;
import com.eagle.bank.exception.NotFoundException;
import com.eagle.bank.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/v1/users")
public class UserController {
    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        user.setCreatedTimestamp(Instant.now().toString());
        user.setUpdatedTimestamp(Instant.now().toString());
        return ResponseEntity.status(201).body(repository.save(user));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> fetchUser(@PathVariable String userId) {
        User user = repository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Use not found :" + userId));
        return ResponseEntity.ok(user);

    }

    @PatchMapping("/{userId}")
    public ResponseEntity<User> updateUser(@PathVariable String userId, @RequestBody User updated) {
        return repository.findById(userId).map(user -> {
            if (updated.getName() != null) user.setName(updated.getName());
            if (updated.getEmail() != null) user.setEmail(updated.getEmail());
            if (updated.getPhoneNumber() != null) user.setPhoneNumber(updated.getPhoneNumber());
            updateAddress(user, updated);
            user.setUpdatedTimestamp(Instant.now().toString());
            return ResponseEntity.ok(repository.save(user));
        }).orElseThrow(() -> new NotFoundException("Use not found :" + userId));
    }

    private void updateAddress(User user, User updated) {
        if (updated.getAddress() != null) {
            Address existing = user.getAddress();
            Address incoming = updated.getAddress();

            if (incoming.getLine1() != null) existing.setLine1(incoming.getLine1());
            if (incoming.getLine2() != null) existing.setLine2(incoming.getLine2());
            if (incoming.getLine3() != null) existing.setLine3(incoming.getLine3());
            if (incoming.getTown() != null) existing.setTown(incoming.getTown());
            if (incoming.getCounty() != null) existing.setCounty(incoming.getCounty());
            if (incoming.getPostcode() != null) existing.setPostcode(incoming.getPostcode());
        }

    }

    @DeleteMapping("/{userId}")
    public ResponseEntity deleteUser(@PathVariable String userId) {
        return repository.findById(userId).map(user -> {
            repository.delete(user);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<User>> listUsers() {
        return ResponseEntity.ok(repository.findAll());
    }
}
