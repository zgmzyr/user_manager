package com.user.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.user.dto.UserDTO;
import com.user.dto.UserPageDTO;
import com.user.vo.UserVO;
//import com.github.pagehelper.PageInfo;

public interface UserService {

    /**
     * 新增用户
     */
    void addUser(UserDTO dto);

    /**
     * 修改用户
     */
    void updateUser(UserDTO dto);

    /**
     * 逻辑删除用户
     */
    void deleteUser(Long id);

    /**
     * 启用/禁用状态
     */
    void changeStatus(Long id, Integer status);

    /**
     * 分页查询用户
     */
    IPage<UserVO> getUserPage(UserPageDTO dto);
}