package com.heima.wemedia.service;

import java.util.Date;

public interface WmNewsTaskService {

    /**
     * 添加任务到延迟队列中
     * @param id 文章id
     * @param publichTime 发布时间
     */
    public void addNewsToTask(Integer id, Date publichTime);

    /**
     * 消费任务审核文章
     */
    public void scanNewsByTask();

}
