package com.example.javasample.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.javasample.domain.TenantDO;

/**
 * TenantMapper
 *
 * @author Kylin
 */
public interface TenantMapper extends BaseMapper<TenantDO> {

    /**
     * 物理删除
     *
     * @param tenantId 租户ID
     */
    int physicallyDelete(Long tenantId); // MyBatis-Plus 通用 mapper 可以和自定义 mapper 混用

}
