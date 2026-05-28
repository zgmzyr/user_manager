package com.user.vo;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户返回VO
 */
@Data
public class UserVO {
    private Long id;
    private String username;
    private String phone;
    private Integer gender;
    private Integer status;
    private LocalDateTime createTime;
}