package com.ryan.dubbo.demo.dubbotripleserver.service;

import com.ryan.dubbo.demo.grpc.GreeterServiceGrpc;
import com.ryan.dubbo.demo.grpc.HelloReply;
import com.ryan.dubbo.demo.grpc.HelloRequest;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * @ClassName GreeterGrpcService
 * @Description TODO
 * @Author ryan
 * @Date 2026/1/7 12:22
 * @Version 1.0
 * grpc  grpc server
 *
 * triple  ->多语言，grpc server上
 * dubbo server  grpc <-  grpc client
 * grpc server
 *
 **/
@DubboService(protocol = "tri")
@Slf4j
public class GreeterGrpcService
        extends GreeterServiceGrpc.GreeterServiceImplBase {

    @Override
    public void sayHello(
            HelloRequest request,
            StreamObserver<HelloReply> responseObserver) {

        HelloReply reply =
                HelloReply.newBuilder()
                        .setMessage("Hello " + request.getName())
                        .build();
//        log.info("=======================跨语言grpc server，tri协议调用");

        responseObserver.onNext(reply);
        responseObserver.onCompleted();
    }
}

