package com.ryan.demo.dubbo.servera.service.impl.dubbo;

import com.ryan.dubbo.demo.api.UserBService;
import com.ryan.dubbo.demo.api.dto.UserBDTO;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * @ClassName UserBRpcServiceImpl
 * @Description TODO
 * @Author ryan
 * @Date 2025/12/31 14:38
 * @Version 1.0
 **/
@DubboService(protocol = "dubbo")
public class UserBRpcServiceImpl implements UserBService {
    @Override
    public UserBDTO getUserB(Long id) {
        System.out.println("user b rpc");
        return new UserBDTO(id,"User B Rpc");
    }
}
