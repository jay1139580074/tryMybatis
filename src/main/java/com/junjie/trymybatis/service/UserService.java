package com.junjie.trymybatis.service;

import com.junjie.trymybatis.mapper.UserMapper;
import com.junjie.trymybatis.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public List<User> findAll(){
        return userMapper.findAll();
    }

    public User findById(Long id){
        return userMapper.findById(id);
    }

    public User addUser(User user) {
        userMapper.addUser(user);
        return user;
    }

    public User findUser(User user) {
        return userMapper.findUser(user);
    }
}
