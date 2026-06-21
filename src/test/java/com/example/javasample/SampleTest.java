package com.example.javasample;

import com.baomidou.mybatisplus.core.toolkit.Assert;
import com.example.javasample.domain.BlogDO;
import com.example.javasample.mapper.BlogMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * JavaSampleTest
 *
 * @author Kylin
 */
@SpringBootTest
public class SampleTest {

    @Autowired
    private BlogMapper blogMapper;

    @Test
    public void testSelect() {
        System.out.println(("----- selectAll method test ------"));
        List<BlogDO> blogList = blogMapper.list(null);
        Assert.isTrue(!blogList.isEmpty(), "");
        blogList.forEach(System.out::println);
    }

}
