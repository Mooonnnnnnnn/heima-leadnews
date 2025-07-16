package com.heima.user.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.model.admin.pojos.ApUserRealname;
import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.user.dtos.AuthDto;
import org.springframework.web.bind.annotation.RequestBody;

public interface ApUserRealnameService extends IService<ApUserRealname> {

    /**
     * 查询列表
     * @param dto
     * @return
     */
    ResponseResult loadListByStatus(AuthDto dto);

    /**
     * 审核失败
     * @param dto
     * @return
     */
    ResponseResult authFail(AuthDto dto);

    /**
     * 审核成功
     * @param dto
     * @return
     */
    ResponseResult authPass(AuthDto dto);
}
