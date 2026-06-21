package com.example.javasample.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.javasample.domain.UserDO;

/**
 * IUserService
 *
 * @author Kylin
 */
public interface IUserService extends IService<UserDO> {

    UserDO detail(Long userId);

}
