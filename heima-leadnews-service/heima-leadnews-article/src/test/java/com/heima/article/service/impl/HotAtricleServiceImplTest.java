package com.heima.article.service.impl;

import com.heima.article.ArticleApplication;
import com.heima.article.service.HotAtricleService;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.ws.rs.core.Application;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = ArticleApplication.class)
@RunWith(SpringRunner.class)
class HotAtricleServiceImplTest {


    @Autowired
    private HotAtricleService hotAtricleService;


    @Test
    void computeHotArticle() {
        hotAtricleService.computeHotArticle();
    }
}