package com.example.engineeringDigest.service;

import com.example.engineeringDigest.entity.User;
import org.bson.types.ObjectId;

import java.util.List;
import java.util.Optional;
public interface UserService {
  public List<User> getAllUsers();
  public Optional<User> getUserById(ObjectId id);
  public User createUser(User user);
  public User findByUserName(String userName);
  public void deleteUser(ObjectId id);

}
