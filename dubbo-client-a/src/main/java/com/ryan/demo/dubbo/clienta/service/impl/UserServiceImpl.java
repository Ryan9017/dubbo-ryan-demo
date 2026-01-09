package com.ryan.demo.dubbo.clienta.service.impl;

import com.ryan.demo.dubbo.clienta.service.IUserService;
import com.ryan.dubbo.demo.api.UserBService;
import com.ryan.dubbo.demo.api.dto.UserBDTO;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Service;

/**
 * @ClassName UserServiceImpl
 * @Description TODO
 * @Author ryan
 * @Date 2025/12/31 15:01
 * @Version 1.0
 **/
@Service
public class UserServiceImpl implements IUserService {

    @DubboReference(protocol = "dubbo")
    private UserBService userBService;

    @Override
    public UserBDTO getUserB(Long id) {
        return userBService.getUserB(id);
    }
}
