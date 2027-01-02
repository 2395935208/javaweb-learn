package org.example.service;

import org.example.dto.ArticleCreateDTO;
import org.example.entity.Article;
import org.example.mapper.ArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ArticleService {
    @Autowired
    private ArticleMapper articleMapper;
    public String publish(ArticleCreateDTO articleCreateDTO){
        String title=articleCreateDTO.getTitle();
        String content=articleCreateDTO.getContent();
        //判断标题是否为空或着全是空白字符啊
        if(title==null||title.isBlank()){
            return "文章标题不能为空";
        }
        //判断标题长度是否超过了200
        if(title.length()>200){
            return "标题长度不能超过200个字符";
        }
        //判断正文是否为空
        if(content==null||content.isBlank()){
            return "文章正文不能为空";
        }
        //创建Article类对象
        Article article =new Article();
        article.setTitle(title);
        article.setContent(content);
        article.setAuthorId(1L);
        //注入到数据库
        int rows=articleMapper.insert(article);
        //判断是否成功插入
        if(rows>0){
            return "发布文章成功";
        }
        return "发布文章失败";
    }
}
