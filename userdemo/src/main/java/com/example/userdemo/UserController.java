package com.example.userdemo;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

	private UserService userService;
	public UserController(UserService userService) {
		this.userService=userService;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public void save(@RequestBody User user) {
	    userService.save(user);
	}
	
	@GetMapping("/{id}")
	public User find(@PathVariable int id) {
	    return userService.find(id).get();
	}
	
	@GetMapping
	public List<User> findAll(){
		return userService.findAll();
	}
	@PutMapping("/{id}")
	public void update(@PathVariable int id, @RequestBody User user) {
		user.setId(id);
		userService.save(user); // Saves the updated user data
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable int id) {
		userService.deleteById(id); // Deletes the user by id
	}
}
