package com.ryan.dubbo.demo.dubbotripleclient.configuration;

/**
 * @ClassName DubboGrpcChannelFactory
 * @Description TODO
 * @Author ryan
 * @Date 2026/1/9 16:19
 * @Version 1.0
 **/
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class DubboGrpcChannelFactory {

    private static final Map<String, ManagedChannel> CHANNEL_CACHE = new ConcurrentHashMap<>();

    private DubboGrpcChannelFactory() {}

    public static ManagedChannel getChannel(String host, int port) {
        String key = host + ":" + port;

        return CHANNEL_CACHE.computeIfAbsent(key, k ->
                ManagedChannelBuilder
                        .forAddress(host, port)
                        .usePlaintext()   // 本地 benchmark
                        .build()
        );
    }

    public static void shutdownAll() {
        CHANNEL_CACHE.values().forEach(channel -> {
            if (!channel.isShutdown()) {
                channel.shutdown();
            }
        });
    }
}

