package com.ryan.dubbo.demo.dubbotripleclient.controller;

import com.ryan.benchmark.core.api.BenchmarkRequest;
import com.ryan.benchmark.core.api.BenchmarkRunner;
import com.ryan.dubbo.demo.dubbotripleclient.service.GreeterServiceGrpc;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName BenchmarkController
 * @Description TODO
 * @Author ryan
 * @Date 2026/1/9 15:59
 * @Version 1.0
 **/
@RestController
@Slf4j
public class BenchmarkController {

    private final GreeterServiceGrpc greeterServiceGrpc;

    public BenchmarkController(GreeterServiceGrpc greeterServiceGrpc) {
        this.greeterServiceGrpc = greeterServiceGrpc;
    }

    @GetMapping("/benchmark")
    public String benchmark(){
        try {
            BenchmarkRunner.run(
                    new BenchmarkRequest(
                            "dubbo-grpc",
                            "Dubbo gRPC 本地性能测试",
                            100,
                            10_000,
                            1
                    ),
                    () -> greeterServiceGrpc.sendGrpc("Dubbo gRPC")
            );
        } catch (Exception e) {
            log.error("e:{}",e);
            return "Dubbo gRPC benchmark has error!";
        }
        return "Dubbo gRPC benchmark success!";

    }

}
