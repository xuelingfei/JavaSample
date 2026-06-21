package com.example.javasample.mapper;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.javasample.domain.BookDO;

/**
 * BookMapper
 *
 * @author Kylin
 */
public interface BookMapper extends BaseMapper<BookDO> {

    @InterceptorIgnore(tenantLine = "true")
    IPage<BookDO> listPage(IPage<BookDO> page, BookDO book);

}
