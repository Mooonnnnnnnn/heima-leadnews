package com.heima.model.user.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthDto {

    private Integer id;

    private String msg;

    private Integer page;

    private Integer size;

    private Integer status;
}
