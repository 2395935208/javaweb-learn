package org.example.controller;

import org.example.dto.RegisterDTO;
import org.example.entity.User;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/{id}")
    public String getuserById(@PathVariable Long id){
        User user =userService.getUserById(id);
        if(user==null){
            return"用户不存在";
        }
        return user.getNickname();
    }
//注册业务接口
    @PostMapping("/register")
    public String register(@RequestBody RegisterDTO registerDTO ){
        return userService.register(registerDTO);
    }
}
