package com.heima.admin.controller.v1;

import com.heima.admin.service.impl.ApAdminService;
import com.heima.model.admin.dtos.AdUserDto;
import com.heima.model.common.dtos.ResponseResult;
import org.apache.hadoop.hbase.protobuf.generated.AdminProtos;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApAdminLoginController {

    @Autowired
    private ApAdminService apAdminService;

    @PostMapping("/login/in")
    public ResponseResult login(@RequestBody AdUserDto dto) {
        return apAdminService.login(dto);
    }
}
