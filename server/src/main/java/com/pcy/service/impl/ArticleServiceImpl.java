package com.pcy.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.entity.Article;
import com.pcy.entity.User;
import com.pcy.mapper.ArticleMapper;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    //添加文章
    public int addArticle(Article article) {
        return articleMapper.addArticle(article);
    }

    //根据文章Id删除
    public int deleteArticle(int articleId) {
        return articleMapper.deleteArticle(articleId);
    }

    //文章分页查询
    public PageResult userPageQuery(AdminPageQueryDTO adminPageQueryDTO) {
        //PageHelper插件
        //开始分页查询
        PageHelper.startPage(adminPageQueryDTO.getPage(),adminPageQueryDTO.getPageSize());
        Page<Article> page = articleMapper.pageQuery(adminPageQueryDTO);
        long total = page.getTotal();
        List<Article> records = page.getResult();
        return new PageResult(total,records);
    }

    //根据文章id查询文章
    public Result<Article> pageById(int articleId) {
        Article article = articleMapper.pageById(articleId);
        return Result.success(article);
    }


}
