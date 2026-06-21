package com.example.javasample.mapper;

import com.example.javasample.domain.VehicleDO;

import java.util.List;

/**
 * VehicleMapper
 *
 * @author Kylin
 */
public interface VehicleMapper {

    List<VehicleDO> list(VehicleDO vehicle);

}
