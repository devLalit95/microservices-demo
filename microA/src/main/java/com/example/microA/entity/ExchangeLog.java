package com.example.microA.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Table(name = "exchange_logs")
public class ExchangeLog {

    // Getters and Setters
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceBStatus;

    private String sentMessage;

    private String responseFromServiceB;

    private LocalDateTime timestamp;

    // Constructors
    public ExchangeLog() {}

    public ExchangeLog(String serviceBStatus, String sentMessage, String responseFromServiceB) {
        this.serviceBStatus = serviceBStatus;
        this.sentMessage = sentMessage;
        this.responseFromServiceB = responseFromServiceB;
        this.timestamp = LocalDateTime.now();
    }

}