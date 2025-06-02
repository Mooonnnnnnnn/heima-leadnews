package com.heima.wemedia.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.wemedia.dtos.ChannelDto;
import com.heima.model.wemedia.pojos.WmChannel;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

public interface WmChannelService extends IService<WmChannel> {

    /**
     * 查询所有频道
     * @return
     */
    public ResponseResult findAll();

    /**
     *  删除频道
     * @param id
     * @return
     */
    public ResponseResult delete(Integer id);

    /**
     * 分页查询频道
     * @param dto
     * @return
     */
    public ResponseResult list(ChannelDto dto);

    /**
     * 频道保存
     * @param wmChannel
     * @return
     */
    public ResponseResult savechannel(WmChannel wmChannel);

    /**
     * 修改频道
     * @param wmChannel
     * @return
     */
    public ResponseResult updatechannel(WmChannel wmChannel);

}