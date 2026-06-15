package org.example.cloud.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.ThreadPoolExecutor;

@Configuration
@EnableAsync//标志开启异步任务
public class AsyncConfig {

    @Bean("estateExecutor")//表明把这个方法返回的对象注册到Spring容器中名为"estateExecutor"
    public ThreadPoolTaskExecutor estateExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);
        executor.setMaxPoolSize(8);
        executor.setQueueCapacity(200);
        executor.setThreadNamePrefix("estate-async-");
        // 拒绝策略：由调用者线程执行
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        executor.setWaitForTasksToCompleteOnShutdown(true);//系统关闭时不会中断任务而是等待60秒
        executor.setAwaitTerminationSeconds(60);
        executor.initialize();
        return executor;
    }
}
