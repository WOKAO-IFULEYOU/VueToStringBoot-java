package com.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.TestEntity;
import com.response.UserResponse;

@Service
public class UserService {

	@Autowired
	UserResponse userResponse;

	public List<TestEntity> getUser(int id) {
		List<TestEntity> list = userResponse.getTest(id);
	return list;
	}
}
