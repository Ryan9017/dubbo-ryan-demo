package com.ryan.dubbo.demo.dubbotripleclient.service.impl;

import com.ryan.dubbo.demo.dubbotripleclient.configuration.DubboGrpcChannelFactory;
import com.ryan.dubbo.demo.dubbotripleclient.service.GreeterServiceGrpc;
import com.ryan.dubbo.demo.grpc.HelloReply;
import com.ryan.dubbo.demo.grpc.HelloRequest;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.stereotype.Service;

/**
 * @ClassName GreeterServiceGrpc
 * @Description TODO
 * @Author ryan
 * @Date 2026/1/9 16:01
 * @Version 1.0
 **/

@Service
public class GreeterServiceGrpcImpl implements GreeterServiceGrpc {

    /**
     * Channel 全局复用
     */
    private static final ManagedChannel CHANNEL =
            DubboGrpcChannelFactory.getChannel("172.20.10.2", 50051);

    /**
     * Stub 复用（blocking stub 是线程安全的）
     */
    private static final com.ryan.dubbo.demo.grpc.GreeterServiceGrpc.GreeterServiceBlockingStub STUB =
            com.ryan.dubbo.demo.grpc.GreeterServiceGrpc.newBlockingStub(CHANNEL);

    @Override
    public String sendGrpc(String name) {

        HelloReply reply =
                STUB.sayHello(
                        HelloRequest.newBuilder()
                                .setName(name + " Java-gRPC")
                                .build()
                );

        return reply.getMessage();
    }
}

