package com.example.erplite.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

@Configuration
@EnableAsync
public class ThreadPoolConfig {

    @Bean("taskExecutor")
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        // Core pool size: CPU cores + 1
        int cores = Runtime.getRuntime().availableProcessors();
        executor.setCorePoolSize(cores + 1);
        // Max pool size: CPU cores * 2
        executor.setMaxPoolSize(cores * 2);
        // Queue capacity
        executor.setQueueCapacity(1000);
        // Keep alive seconds
        executor.setKeepAliveSeconds(60);
        // Thread name prefix
        executor.setThreadNamePrefix("erp-async-");
        // Rejection policy: Caller runs
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        executor.initialize();
        return executor;
    }
}
