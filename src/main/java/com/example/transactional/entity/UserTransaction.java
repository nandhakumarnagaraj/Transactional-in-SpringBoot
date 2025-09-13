package com.example.transactional.entity;

import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class UserTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private Timestamp createdAt;

 // In UserTransaction
    @ManyToOne
    @JoinColumn(name = "sender_id")
    @JsonBackReference("sent")
    private User fromUser;

    @ManyToOne
    @JoinColumn(name = "receiver_id")
    @JsonBackReference("received")
    private User toUser;
    
    private double amount;

}
