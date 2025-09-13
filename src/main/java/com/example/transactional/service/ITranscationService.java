package com.example.transactional.service;

import com.example.transactional.entity.UserTransaction;

public interface ITranscationService {
	
	UserTransaction Create(int senderId, int receiverId, double amount);

	UserTransaction Get(int id);
}
