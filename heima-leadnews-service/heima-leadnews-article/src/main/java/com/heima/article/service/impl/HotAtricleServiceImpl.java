package com.heima.article.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.heima.apis.wemedia.IWemediaClient;
import com.heima.article.mapper.ApArticleMapper;
import com.heima.article.service.HotAtricleService;
import com.heima.common.constants.ArticleConstants;
import com.heima.common.redis.CacheService;
import com.heima.model.article.pojos.ApArticle;
import com.heima.model.article.vos.HotArticleVo;
import com.heima.model.common.dtos.ResponseResult;
import com.heima.model.wemedia.pojos.WmChannel;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.joda.time.DateTime;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@Transactional
public class HotAtricleServiceImpl implements HotAtricleService {


    @Autowired
    private ApArticleMapper articleMapper;

    @Autowired
    private CacheService cacheService;

    @Override
    public void computeHotArticle() {
        //查询前5天的文章数据
        Date dateParam = DateTime.now().minusDays(5).toDate();
        List<ApArticle> apArticleList = articleMapper.findArticleListByLast5days(dateParam);
        //计算文章分值
        List<HotArticleVo> hotArticleVoList=computeHotArticle(apArticleList);
        //为每个频道缓存30条分值较高文章
        cacheTagToRedis(hotArticleVoList);
    }

    //计算文章分值
    private List<HotArticleVo> computeHotArticle(List<ApArticle> apArticleList) {


        List<HotArticleVo> hotArticleVoList=new ArrayList<>();

        if (apArticleList!=null&&apArticleList.size()>0){
            for (ApArticle apArticle : apArticleList) {
                HotArticleVo hot = new HotArticleVo();
                BeanUtils.copyProperties(apArticle,hot);
                Integer score=computeScore(apArticle);
                hot.setScore(score);
                hotArticleVoList.add(hot);
            }
        }

        return hotArticleVoList;
    }

    //计算具体分值
    private Integer computeScore(ApArticle apArticle) {
        Integer score=0;
        if (apArticle.getLikes()!=null){
            score+= apArticle.getLikes()*3;
        }
        if (apArticle.getViews()!=null){
            score+= apArticle.getViews();
        }
        if (apArticle.getComment()!=null){
            score+= apArticle.getComment()*5;
        }
        if (apArticle.getCollection()!=null){
            score+= apArticle.getCollection()*8;
        }
        return score;
    }

    @Autowired
    private IWemediaClient wemediaClient;

    //为每个频道缓存30条分值较高文章
    private void cacheTagToRedis(List<HotArticleVo> hotArticleVoList) {
        ResponseResult responseResult = wemediaClient.getChannels();
        if (responseResult.getCode().equals(200)){
            String channelJSON = JSON.toJSONString(responseResult.getData());
            List<WmChannel> wmChannels = JSON.parseArray(channelJSON, WmChannel.class);
            if (wmChannels!=null&&wmChannels.size()>0){
                for (WmChannel wmChannel : wmChannels) {
                    List<HotArticleVo> hotArticleVos = hotArticleVoList.stream().filter(x -> x.getChannelId().equals(wmChannel.getId())).collect(Collectors.toList());
                    hotArticleVos = hotArticleVos.stream().sorted(Comparator.comparing(HotArticleVo::getScore).reversed()).collect(Collectors.toList());
                    if (hotArticleVos.size()>30){
                        hotArticleVos = hotArticleVos.subList(0,30);
                    }
                    cacheService.set(ArticleConstants.HOT_ARTICLE_FIRST_PAGE+wmChannel.getId(),JSON.toJSONString(hotArticleVos));
                }
            }
        }
        hotArticleVoList= hotArticleVoList.stream().sorted(Comparator.comparing(HotArticleVo::getScore).reversed()).collect(Collectors.toList());
        if (hotArticleVoList.size()>30){
            hotArticleVoList = hotArticleVoList.subList(0,30);
        }
        cacheService.set(ArticleConstants.HOT_ARTICLE_FIRST_PAGE+ArticleConstants.DEFAULT_TAG,JSON.toJSONString(hotArticleVoList));
    }
}

















