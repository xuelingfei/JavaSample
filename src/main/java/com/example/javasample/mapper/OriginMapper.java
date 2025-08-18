package com.example.javasample.mapper;

import com.example.javasample.domain.Origin;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * OriginMapper
 *
 * @author Kylin
 */
public interface OriginMapper {

    List<Origin> list(Origin origin);

    int add(Origin origin);

    boolean edit(Origin origin);

    Origin detail(Long originId);

    int delete(Long originId);

    int physicallyDelete(Long originId);

    int batchAdd(@Param("originList") List<Origin> originList);

}
