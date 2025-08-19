package com.example.javasample.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.javasample.domain.UserDO;
import com.example.javasample.mapper.UserMapper;
import com.example.javasample.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * UserServiceImpl
 *
 * @author Kylin
 */
@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<UserDO> list(UserDO user) {
//        QueryWrapper<UserDO> queryWrapper = new QueryWrapper<>();
//        if (user != null) {
//            if (user.getId() != null) {
//                queryWrapper.eq("id", user.getId());
//            }
//            if (user.getName() != null) {
//                queryWrapper.like("name", user.getName());
//            }
//            if (user.getEmail() != null) {
//                queryWrapper.like("email", user.getEmail());
//            }
//            if (user.getTenantId() != null) {
//                queryWrapper.eq("tenant_id", user.getTenantId());
//            }
//        }
        // 这里更推荐用 LambdaQueryWrapper，可以避免硬编码数据库字段
        LambdaQueryWrapper<UserDO> queryWrapper = new LambdaQueryWrapper<>();
        if (user != null) {
            if (user.getId() != null) {
                queryWrapper.eq(UserDO::getId, user.getId());
            }
            if (user.getName() != null) {
                queryWrapper.eq(UserDO::getName, user.getName());
            }
            if (user.getEmail() != null) {
                queryWrapper.eq(UserDO::getEmail, user.getEmail());
            }
            if (user.getTenantId() != null) {
                queryWrapper.eq(UserDO::getTenantId, user.getTenantId());
            }
        }
        return userMapper.selectList(queryWrapper);
    }

    @Override
    public int add(UserDO user) {
        return userMapper.insert(user);
    }

    @Override
    public int edit(UserDO user) {
        return userMapper.updateById(user);
    }

    @Override
    public int delete(Long userId) {
        return userMapper.deleteById(userId);
    }

}
