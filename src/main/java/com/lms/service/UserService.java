package com.lms.service;

import com.lms.dao.UserDAO;
import com.lms.model.User;
import com.lms.util.PasswordUtil;
import com.lms.util.ValidationUtil;

import java.util.List;

public class UserService {

	public int register(User user) {

	    if (!ValidationUtil.isValidEmail(user.getEmail()) ||
	        !ValidationUtil.isValidPassword(user.getPassword()) ||
	        !ValidationUtil.isValidAge(user.getAge()) ||
	        !ValidationUtil.isValidSalary(user.getSalary()) ||
	        !ValidationUtil.isValidCreditScore(user.getCreditScore())) {
	        return UserDAO.ERROR;
	    }

	    user.setPassword(PasswordUtil.hash(user.getPassword())); // hash before save
	    return UserDAO.registerUser(user);
	}

    public User login(String email, String password) {
        return UserDAO.validateUser(email, password);
    }

    public List<?> getUserLoans(int userId) {
        return UserDAO.getUserLoans(userId);
    }
}