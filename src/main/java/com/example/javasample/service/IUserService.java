package com.example.javasample.service;

import com.example.javasample.domain.UserDO;

import java.util.List;

/**
 * IUserService
 *
 * @author Kylin
 */
public interface IUserService {

    List<UserDO> list(UserDO user);

    int add(UserDO user);

    int edit(UserDO user);

    int delete(Long userId);

}
