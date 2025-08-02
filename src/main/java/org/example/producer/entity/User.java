package org.example.producer.entity;

import lombok.Data;

@Data
public class User {
    private final String name;
    private final String email;
    private final int age;
}
