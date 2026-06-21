package com.example.javasample.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 面包车
 *
 * @author Kylin
 */
@Schema(name = "面包车", description = "面包车对象")
@Data
@EqualsAndHashCode(callSuper = true)
public class VanDO extends VehicleDO {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "电动推拉门")
    private Integer powerSlidingDoor;

}
