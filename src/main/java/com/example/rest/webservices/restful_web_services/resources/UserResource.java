package com.example.rest.webservices.restful_web_services.resources;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.rest.webservices.restful_web_services.DAO.UserDAOService;
import com.example.rest.webservices.restful_web_services.users.Users;

@RestController
public class UserResource {

	@Autowired
	private UserDAOService userDAOservice;

	@GetMapping("/users/retrieve-all")
	public List<Users> retrieveAllUsers() {
		return userDAOservice.findAll();
	}

	@GetMapping("/post/users/{id}")
	public Users retrieveUser(@PathVariable int id) {
		return userDAOservice.findUser(id);
	}
	
	@PostMapping("/post/users")
	public ResponseEntity<Users> addUsers(@RequestBody Users user){
		Users savedUser = userDAOservice.save(user);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("{id}")
				.buildAndExpand(savedUser.getId()).toUri();
		return ResponseEntity.created(location).build();
	}
}
