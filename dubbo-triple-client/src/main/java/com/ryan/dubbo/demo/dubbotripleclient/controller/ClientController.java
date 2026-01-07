package com.ryan.dubbo.demo.dubbotripleclient.controller;

/**
 * @ClassName ClientController
 * @Description TODO
 * @Author ryan
 * @Date 2026/1/7 17:10
 * @Version 1.0
 **/
import com.ryan.dubbo.demo.api.GreeterService;
import com.ryan.dubbo.demo.grpc.GreeterServiceGrpc;
import com.ryan.dubbo.demo.grpc.HelloReply;
import com.ryan.dubbo.demo.grpc.HelloRequest;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
/**
 * @ClassName ClientController
 * @Description TODO
 * @Author ryan
 * @Date 2026/1/6 13:55
 * @Version 1.0
 **/
@RestController
@Slf4j
public class ClientController {

    @DubboReference(protocol = "tri")
    private GreeterService greeterService;

    @GetMapping("/hello")
    public String hello(@RequestParam String name) {

        HelloRequest request = HelloRequest.newBuilder()
                .setName(name)
                .build();

        String msg = greeterService.sayHello(name);

        return msg;
    }

    @GetMapping("/hello3")
    public String hello3(@RequestParam String name){
        ManagedChannel channel =
                ManagedChannelBuilder
                        .forAddress("172.20.10.2", 50051)
                        .usePlaintext()
                        .build();

        GreeterServiceGrpc.GreeterServiceBlockingStub stub =
                GreeterServiceGrpc.newBlockingStub(channel);

        HelloReply reply =
                stub.sayHello(
                        HelloRequest.newBuilder()
                                .setName(name+" Java-gRPC")
                                .build()
                );

        System.out.println(reply.getMessage());
        return reply.getMessage();
    }
}
