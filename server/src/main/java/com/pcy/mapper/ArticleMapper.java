package com.pcy.mapper;

import com.github.pagehelper.Page;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.entity.Article;
import com.pcy.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ArticleMapper {
    //添加文章
    int addArticle(Article article);
    //根据文章Id删除
    int deleteArticle(int articleId);
    //文章分页查询
    Page<Article> pageQuery(AdminPageQueryDTO adminPageQueryDTO);

    @Select("select * from article where article_id = #{articleId}")
    Article pageById(int articleId);
}
