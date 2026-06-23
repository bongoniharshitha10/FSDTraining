package com.example.userdemo;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
@Service
public class UserService {
  private UserRepository userRepository;
  
  public UserService(UserRepository userRepository) {
	  this.userRepository=userRepository;
  }
@Transactional
  public void save(User user) {
	   userRepository.save(user);
  }
  public Optional<User> find(int id){
	  return userRepository.findById(id);
  }
  
  public List<User> findAll(){
	  return userRepository.findAll();
  }
  @Transactional
  public void update(int id, User user) {
      user.setId(id);
      userRepository.save(user); // JPA automatically updates if the ID already exists
  }

  // 2. ADDED DELETE METHOD
  @Transactional
  public void deleteById(int id) {
	  userRepository.deleteById(id);
  }
}
