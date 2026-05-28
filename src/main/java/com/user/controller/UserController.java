package com.user.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.user.common.result.Result;
import com.user.dto.UserDTO;
import com.user.dto.UserPageDTO;
import com.user.service.UserService;
import com.user.vo.UserVO;
//import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理控制器
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    /**
     * 新增用户
     */
    @PostMapping("/add")
    public Result<Void> addUser(@RequestBody UserDTO dto){
        userService.addUser(dto);
        return Result.success("新增用户成功",null);
    }

    /**
     * 修改用户
     */
    @PutMapping("/update")
    public Result<Void> updateUser(@RequestBody UserDTO dto){
        userService.updateUser(dto);
        return Result.success("修改用户成功",null);
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return Result.success("删除成功",null);
    }

    /**
     * 修改状态 启用/禁用
     */
    @PutMapping("/status/{id}/{status}")
    public Result<Void> changeStatus(@PathVariable Long id,@PathVariable Integer status){
        userService.changeStatus(id,status);
        return Result.success("状态修改成功",null);
    }

    /**
     * 分页查询用户
     */
    @GetMapping("/page")
    public Result<IPage<UserVO>> getUserPage(UserPageDTO dto){
        IPage<UserVO> page = userService.getUserPage(dto);
        return Result.success(page);
    }
}