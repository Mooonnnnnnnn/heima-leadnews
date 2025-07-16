package com.heima.article.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.heima.model.article.dtos.ArticleHomeDto;
import com.heima.model.article.dtos.ArticleInfoDto;
import com.heima.model.article.pojos.ApArticle;
import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.mess.ArticleVisitStreamMess;
import org.springframework.web.bind.annotation.RequestBody;

public interface ApArticleService extends IService<ApArticle> {

    /**
     * 加载文章列表
     * @param dto
     * @param type 1more 2new
     * @return
     */

    public ResponseResult load(ArticleHomeDto dto,Short type);

    public ResponseResult load2(ArticleHomeDto dto,Short type,boolean firstPage);

    ResponseResult loadArticleBehavior( ArticleInfoDto dto);

    void updateScore(ArticleVisitStreamMess mess);

}
