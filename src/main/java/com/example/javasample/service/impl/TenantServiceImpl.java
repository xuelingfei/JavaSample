package com.example.javasample.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.javasample.domain.TenantDO;
import com.example.javasample.mapper.TenantMapper;
import com.example.javasample.service.ITenantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * TenantServiceImpl
 *
 * @author Kylin
 */
@Service
public class TenantServiceImpl implements ITenantService {

    @Autowired
    private TenantMapper tenantMapper;

    @Override
    public List<TenantDO> list(TenantDO tenant) {
        QueryWrapper<TenantDO> queryWrapper = new QueryWrapper<>();
        if (tenant != null) {
            if (tenant.getId() != null) {
                queryWrapper.eq("id", tenant.getId());
            }
            if (tenant.getName() != null) {
                queryWrapper.like("name", tenant.getName());
            }
            if (tenant.getPhone() != null) {
                queryWrapper.like("phone", tenant.getPhone());
            }
            if (tenant.getContact() != null) {
                queryWrapper.eq("contact", tenant.getContact());
            }
        }
        return tenantMapper.selectList(queryWrapper);
    }

}
