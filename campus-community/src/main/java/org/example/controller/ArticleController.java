package org.example.controller;

import org.example.dto.ArticleCreateDTO;
import org.example.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/article")
public class ArticleController {
    @Autowired
    private ArticleService articleService;
    @PostMapping("/publish")
    public String publish(@RequestBody ArticleCreateDTO articleCreateDTO){
        return articleService.publish(articleCreateDTO);
    }
}
