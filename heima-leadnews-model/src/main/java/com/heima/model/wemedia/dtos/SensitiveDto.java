package com.heima.model.wemedia.dtos;

import com.heima.model.common.dtos.PageRequestDto;
import lombok.Data;

import javax.annotation.sql.DataSourceDefinition;

@Data
public class SensitiveDto extends PageRequestDto {

    private String name;

    private Integer page;

    private Integer size;
}
