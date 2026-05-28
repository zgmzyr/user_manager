package com.user.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
//import com.github.pagehelper.PageHelper;
//import com.github.pagehelper.PageInfo;
import com.user.dto.UserDTO;
import com.user.dto.UserPageDTO;
import com.user.entity.User;
import com.user.mapper.UserMapper;
import com.user.service.UserService;
import com.user.vo.UserVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    @Override
    public void addUser(UserDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setPhone(dto.getPhone());
        user.setGender(dto.getGender());
        user.setStatus(dto.getStatus() == null ? 1 : dto.getStatus());
        userMapper.insert(user);
    }

    @Override
    public void updateUser(UserDTO dto) {
        User user = new User();
        user.setId(dto.getId());
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setPhone(dto.getPhone());
        user.setGender(dto.getGender());
        user.setStatus(dto.getStatus());
        userMapper.updateById(user);
    }

    @Override
    public void deleteUser(Long id) {
        userMapper.deleteById(id);
    }

    @Override
    public void changeStatus(Long id, Integer status) {
        User user = new User();
        user.setId(id);
        user.setStatus(status);
        userMapper.updateById(user);
    }

    @Override
    public IPage<UserVO> getUserPage(UserPageDTO dto) {
//        PageHelper.startPage(dto.getPageNum(), dto.getPageSize());
//        List<User> userList = userMapper.selectList(null);

        IPage<User> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        IPage<User> result = userMapper.selectPage(page, null);
        List<User> userList = result.getRecords();
        // 条件过滤
        userList =
                userList.stream().filter(user -> {
            boolean flag = true;
            if (StringUtils.hasText(dto.getUsername())) {
                flag = user.getUsername().contains(dto.getUsername());
            }
            if (dto.getStatus() != null) {
                flag = flag && user.getStatus().equals(dto.getStatus());
            }
            return flag;
        }).collect(Collectors.toList());

        List<UserVO> voList = userList.stream().map(user -> {
            UserVO vo = new UserVO();
            vo.setId(user.getId());
            vo.setUsername(user.getUsername());
            vo.setPhone(user.getPhone());
            vo.setGender(user.getGender());
            vo.setStatus(user.getStatus());
            vo.setCreateTime(user.getCreateTime());
            return vo;
        }).collect(Collectors.toList());
//        return new IPage<>(voList);
        IPage<UserVO> page2 = new Page<>(dto.getPageNum(), dto.getPageSize());
        page2.setRecords(voList);
        return page2;


    }
}