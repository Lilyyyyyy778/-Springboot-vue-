package com.pcy.controller.admin;

import com.pcy.context.BaseContext;
import com.pcy.dto.AdminPageQueryDTO;
import com.pcy.entity.Article;
import com.pcy.result.PageResult;
import com.pcy.result.Result;
import com.pcy.service.ArticleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.time.LocalDate;


@RestController
@RequestMapping("/admin/article")
@Api(tags = "文章信息操作接口")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @PostMapping("/addArticle")
    @ApiOperation("/添加文章")
    public Result addArticle(@RequestBody Article article){
        article.setPublisherId(BaseContext.getCurrentId().intValue());
        int n= articleService.addArticle(article);
        if(n==1){
            return Result.success("添加成功");
        }
        return Result.error("添加失败");
    }

    @PostMapping("/deleteArticle")
    @ApiOperation("删除文章")
    public Result deleteArticle(@RequestParam int articleId){
        int n=articleService.deleteArticle(articleId);
        if(n==1){
            return Result.success("删除成功");
        }
        return Result.error("删除失败");
    }

    /**
     * 文章分页查询
     * @param adminPageQueryDTO
     * @return
     */
    @PostMapping("/pageList")
    @ApiOperation("文章分页查询")
    public Result<PageResult> page(@RequestBody AdminPageQueryDTO adminPageQueryDTO){
        PageResult pageResult = articleService.userPageQuery(adminPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 文章详细查询
     * @param articleId
     * @return
     */
    @GetMapping("/pageById")
    @ApiOperation("文章详细查询")
    public Result<Article> pageById(@RequestParam int articleId){
        return articleService.pageById(articleId);
    }
}
