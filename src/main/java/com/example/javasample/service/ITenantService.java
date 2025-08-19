package com.example.javasample.service;

import com.example.javasample.domain.TenantDO;

import java.util.List;

/**
 * ITenantService
 *
 * @author Kylin
 */
public interface ITenantService {

    List<TenantDO> list(TenantDO tenant);

}
