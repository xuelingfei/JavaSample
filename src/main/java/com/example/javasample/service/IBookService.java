package com.example.javasample.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.javasample.domain.BookDO;

/**
 * IBookService
 *
 * @author Kylin
 */
public interface IBookService extends IService<BookDO> {

    IPage<BookDO> selectPage(BookDO book, int pageNum, int pageSize);

    IPage<BookDO> listPage(BookDO book, int pageNum, int pageSize);

}
