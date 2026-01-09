package com.ryan.demo.dubbo.clienta.controller;

import com.ryan.benchmark.core.api.BenchmarkRequest;
import com.ryan.benchmark.core.api.BenchmarkRunner;
import com.ryan.demo.dubbo.clienta.service.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName BenchmarkController
 * @Description TODO
 * @Author ryan
 * @Date 2026/1/9 15:55
 * @Version 1.0
 **/
@RestController
@Slf4j
public class BenchmarkController {
    @Autowired
    private IUserService userService;

    @GetMapping("/benchmark")
    public String benchmark(){
        try {
            BenchmarkRunner.run(
                    new BenchmarkRequest(
                            "dubbo-rpc",
                            "Dubbo RPC 本地性能测试",
                            100,
                            10_000,
                            1
                    ),
                    () -> userService.getUserB(1L)
            );
        } catch (Exception e) {
            log.error("e:{}",e);
            return "Dubbo RPC benchmark has error!";
        }
        return "Dubbo RPC benchmark success!";

    }
}
