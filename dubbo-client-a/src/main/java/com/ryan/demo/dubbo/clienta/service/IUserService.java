package com.ryan.demo.dubbo.clienta.service;


import com.ryan.dubbo.demo.api.dto.UserBDTO;

public interface IUserService {
    UserBDTO getUserB(Long id);
}
