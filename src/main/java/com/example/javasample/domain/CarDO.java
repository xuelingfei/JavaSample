package com.example.javasample.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 轿车
 *
 * @author Kylin
 */
@Schema(name = "轿车", description = "轿车对象")
@Data
@EqualsAndHashCode(callSuper = true)
public class CarDO extends VehicleDO {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "车门数量")
    private Integer doorCount;

}
