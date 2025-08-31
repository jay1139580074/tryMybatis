package com.junjie.trymybatis.mapper;

import com.junjie.trymybatis.model.User;
import org.apache.ibatis.annotations.CacheNamespace;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {
    List<User> findAll();

    User findById(@Param("id") Long id);

    int addUser(User user);

    User findUser(User user);
}

