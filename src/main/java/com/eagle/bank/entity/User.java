package com.eagle.bank.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {
    @Id
    private String id;
    @Column(nullable = false)
    private String name;
    @Embedded
    private Address address;
    @Column(nullable = false)
    private String phoneNumber;
    @Column(nullable = false)
    private String email;
    @JsonIgnore
    private String createdTimestamp;
    @JsonIgnore
    private String updatedTimestamp;
    @PrePersist
    public void generateUserId() {
        if (this.id == null) {
            this.id = UUID.randomUUID().toString();
        }
    }
}
