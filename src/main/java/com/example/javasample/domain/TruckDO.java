package com.example.javasample.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 卡车
 *
 * @author Kylin
 */
@Schema(name = "卡车", description = "卡车对象")
@Data
@EqualsAndHashCode(callSuper = true)
public class TruckDO extends VehicleDO {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "车厢容积（立方米）")
    private Integer boxVolume;

}
