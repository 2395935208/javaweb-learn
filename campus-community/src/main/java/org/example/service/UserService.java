package org.example.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.example.dto.RegisterDTO;
import org.example.entity.User;
import org.example.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;
    public User getUserById(Long id){
        return userMapper.selectById(id);
    }

    //判断用户名是否存在
    public boolean existsByUsername(String username){
        QueryWrapper<User> wrapper=new QueryWrapper<>();
        wrapper.eq("username",username);
        Long count=userMapper.selectCount(wrapper);
        return count > 0;
    }

    //注册业务
    public String register(RegisterDTO registerDTO){
        //先校验参数,看看用户名和密码是否合法
        String username=registerDTO.getUsername();
        String password=registerDTO.getPassword();
        if(username==null||username.isBlank()){
            return"用户名不合法";
        }
        if(password==null||password.isBlank()){
            return "密码不合法";
        }
        //检查用户名是否重复
        if(existsByUsername(username)){
            return "用户名已存在";
        }
        //不重复就密码哈希处理
        BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
        String encodespassword =passwordEncoder.encode(password);
        //创建实体类
        User user=new User();
        user.setPassword(encodespassword);
        user.setUsername(username);
        user.setNickname(registerDTO.getNickname());
        //插入数据库
        int rows=userMapper.insert(user);
        if(rows>0){
            return "注册成功";
        }
        return "注册失败";
    }
}
