package com.ryan.dubbo.demo.dubbotripleserver.configuration;

/**
 * @ClassName GrpcServerConfig
 * @Description TODO
 * @Author ryan
 * @Date 2026/1/7 15:16
 * @Version 1.0
 **/

import com.ryan.dubbo.demo.dubbotripleserver.service.GreeterGrpcService;
import io.grpc.Server;
import io.grpc.netty.shaded.io.grpc.netty.NettyServerBuilder;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcServerConfig {

    private Server server;

    @PostConstruct
    public void start() throws Exception {
        this.server = NettyServerBuilder
                .forPort(50051)                     // 👈 gRPC 对外端口
                .addService(new GreeterGrpcService()) // 👈 注册 hello.v1.GreeterService
                .build()
                .start();

        System.out.println("✅ gRPC Server started on port 50051");
    }

    @PreDestroy
    public void stop() {
        if (server != null) {
            server.shutdown();
        }
    }
}
