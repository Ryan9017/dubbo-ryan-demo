package com.ryan.demo.dubbo.clienta.controller;

import com.ryan.demo.dubbo.clienta.service.IUserService;
import com.ryan.dubbo.demo.api.dto.UserBDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName UserController
 * @Description TODO
 * @Author ryan
 * @Date 2025/12/31 14:45
 * @Version 1.0
 **/
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private IUserService userService;

    @GetMapping("/getUserB")
    public UserBDTO getUserB(Long id){
        return userService.getUserB(id);
    }
}
