package com.example.javasample.service;

import com.example.javasample.domain.BlogDO;

import java.util.List;

/**
 * IBlogService
 *
 * @author Kylin
 */
public interface IBlogService {

    List<BlogDO> list(BlogDO blog);

    BlogDO detail(Long blogId);

    int batchAdd(List<BlogDO> blogList);

}
