package com.example.transactional.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String name;

	private Long phoneNumber;

	private double amount;

	// In User
	@OneToMany(mappedBy = "fromUser", cascade = CascadeType.ALL)
	@JsonManagedReference("sent")
	private List<UserTransaction> sentTransactions;

	@OneToMany(mappedBy = "toUser", cascade = CascadeType.ALL)
	@JsonManagedReference("received")
	private List<UserTransaction> receivedTransactions;

}
