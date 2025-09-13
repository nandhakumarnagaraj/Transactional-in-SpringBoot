package com.example.transactional.service;

import com.example.transactional.entity.User;

public interface IUserService {

	public User createUser(User user);

	public User getUser(int id);

}
