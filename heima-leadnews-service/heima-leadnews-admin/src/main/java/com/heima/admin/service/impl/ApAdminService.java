package com.heima.admin.service.impl;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.model.admin.dtos.AdUserDto;
import com.heima.model.admin.pojos.AdUser;
import com.heima.model.common.dtos.ResponseResult;
import org.springframework.web.bind.annotation.RequestBody;

public interface ApAdminService extends IService<AdUser> {
    /**
     * admin 登录
     * @param dto
     * @return
     */
    public ResponseResult login(AdUserDto dto);
}
