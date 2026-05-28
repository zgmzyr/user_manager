package com.user.dto;

import lombok.Data;

/**
 * 用户分页查询条件
 */
@Data
public class UserPageDTO {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String username;
    private Integer status;
}