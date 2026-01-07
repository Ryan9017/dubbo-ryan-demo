package com.ryan.dubbo.demo.dubbotripleserver.service;

import com.ryan.dubbo.demo.api.GreeterService;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * @ClassName GreeterServiceImpl
 * @Description TODO
 * @Author ryan
 * @Date 2026/1/4 15:55
 * @Version 1.0
 * 在 IntelliJ IDEA 中手动标记生成目录为 “Generated Sources Root”
 * 右键点击 grpc-java 文件夹 → “Mark Directory as” → “Generated Sources Root”
 **/
@DubboService(protocol = "tri")
@Slf4j
public class GreeterServiceImpl implements GreeterService {

    @Override
    public String sayHello(String name) {
        log.info("=======================java语言间tri协议调用");
        return "Hello " + name + " from Dubbo Triple";
    }
}

