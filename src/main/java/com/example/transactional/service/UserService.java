package com.example.transactional.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.transactional.entity.User;
import com.example.transactional.repository.UserRepository;

@Service
public class UserService implements IUserService {

	@Autowired
	public UserRepository userRepository;

	@Override
	public User createUser(User user) {

		return userRepository.save(user);
	}

	@Override
	public User getUser(int id) {
		
		return userRepository.findById(id).get();
	}

}
