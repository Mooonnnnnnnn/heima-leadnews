package com.heima.wemedia.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.wemedia.dtos.SensitiveDto;
import com.heima.model.wemedia.pojos.WmSensitive;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

public interface WmSensitiveService extends IService<WmSensitive> {
    /**
     * 删除敏感词
     * @param id
     * @return
     */
    public ResponseResult del(Integer id);

    /**
     * 分页查询敏感词
     * @param dto
     * @return
     */
    public ResponseResult list(SensitiveDto dto);

    /**
     * 修改敏感词
     * @param wmSensitive
     * @return
     */
    public ResponseResult updateSensitive(WmSensitive wmSensitive);

    /**
     * 保存敏感词
     * @param wmSensitive
     * @return
     */
    public ResponseResult saveSensitive(@RequestBody WmSensitive wmSensitive);
}
