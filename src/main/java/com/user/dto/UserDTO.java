package com.user.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 用户新增/修改DTO
 */
@Data
public class UserDTO {

    private Long id;

    @NotBlank(message = "用户名不能为空")
    private String username;

    @NotBlank(message = "密码不能为空")
    private String password;

    private String phone;

    private Integer gender;

    private Integer status;
}