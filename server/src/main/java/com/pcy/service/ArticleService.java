package com.pcy.service;

import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.entity.Article;
import com.pcy.result.PageResult;
import com.pcy.result.Result;

public interface ArticleService {
    //添加文章
    int addArticle(Article article);
    //根据文章Id删除
    int deleteArticle(int articleId);
    //文章分页查询
    PageResult userPageQuery(AdminPageQueryDTO adminPageQueryDTO);
    //根据文章id查询文章
    Result<Article> pageById(int articleId);

}
