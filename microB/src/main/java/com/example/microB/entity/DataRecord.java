package com.example.microB.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name = "data_records")
public class DataRecord {

    // Getters and Setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;

    private String source;

    private LocalDateTime timestamp;

    // Constructors
    public DataRecord() {}

    public DataRecord(String message, String source) {
        this.message = message;
        this.source = source;
        this.timestamp = LocalDateTime.now();
    }

}