package com.heima.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.user.dtos.UserRelationDto;

public interface UserRelationService  {
    /**
     * 关注与取消关注
     * @param userRelationDto
     * @return
     */
    ResponseResult follow(UserRelationDto userRelationDto);

}
