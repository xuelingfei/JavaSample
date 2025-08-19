package com.example.javasample.controller;

import com.example.javasample.domain.UserDO;
import com.example.javasample.service.IUserService;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * UserController
 *
 * @author Kylin
 */
@ApiSupport(order = 3)
@Tag(name = "用户")
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private IUserService userService;

    @ApiOperationSupport(order = 1)
    @Operation(summary = "列表", description = "")
    @GetMapping(value = "/list")
    public List<UserDO> list(@ParameterObject UserDO user) {
        return userService.list(user);
    }

    @ApiOperationSupport(order = 2)
    @Operation(summary = "新增", description = "")
    @PostMapping("/add")
    public int add(@ParameterObject UserDO user) {
        return userService.add(user);
    }

    @ApiOperationSupport(order = 3)
    @Operation(summary = "编辑", description = "")
    @PutMapping("/edit")
    public int edit(@ParameterObject UserDO user) {
        return userService.edit(user);
    }

    @ApiOperationSupport(order = 4)
    @Operation(summary = "删除", description = "")
    @DeleteMapping("/delete/{userId}")
    public int delete(@PathVariable Long userId) {
        return userService.delete(userId);
    }

}
