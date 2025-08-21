package com.example.javasample.service;

import com.example.javasample.domain.VehicleDO;

import java.util.List;

/**
 * IVehicleService
 *
 * @author Kylin
 */
public interface IVehicleService {

    List<VehicleDO> list(VehicleDO vehicle);

}
