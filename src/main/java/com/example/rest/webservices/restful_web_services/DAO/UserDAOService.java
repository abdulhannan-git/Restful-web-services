package com.example.rest.webservices.restful_web_services.DAO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.rest.webservices.restful_web_services.exceptions.UserNotFoundException;
import com.example.rest.webservices.restful_web_services.users.Users;

@Component
public class UserDAOService {
	public static List<Users> users = new ArrayList<Users>();

	public static Integer countUsers = 0;
	static {
		users.add(new Users(++countUsers, "Adam", LocalDate.now().minusYears(25)));
		users.add(new Users(++countUsers, "Eve", LocalDate.now().minusYears(30)));
		users.add(new Users(++countUsers, "God", LocalDate.now().minusYears(31)));
		users.add(new Users(++countUsers, "Serpent", LocalDate.now().minusYears(32)));
		users.add(new Users(++countUsers, "temp", LocalDate.now().minusYears(26)));
	}

	public List<Users> findAll() {
		return users;
	}

//	public Users findUser(int id) {
//		for(Users user: users) {
//			if(user.getId()==id) {
//				return user;
//			}
//		}
//		return null;
//	}

	public Users findUser(int id) {
		return users.stream().filter(u -> u.getId() == id).findFirst()
				.orElseThrow(() -> new UserNotFoundException("User Id: " + id + " Not found!"));
	}

	public Users save(Users user) {
		user.setId(++countUsers);
		users.add(user);
		return user;
	}

}
