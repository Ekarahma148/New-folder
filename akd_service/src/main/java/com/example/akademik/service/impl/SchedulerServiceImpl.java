package com.example.akademik.service.impl;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.akademik.service.SchedulerService;

@Component
@Service
public class SchedulerServiceImpl implements SchedulerService {

    @Override
    // @Scheduled(fixedRate = 30000)
    public void SchedulerFixedRate(){
        System.out.println("1. fixedRate Scheduler berjalan pada:"+ LocalDateTime.now());
    }
    @Override
    // @Scheduled(fixedDelay = 5000)
    public void SchedulerFixedDelay(){
        System.out.println("2. fixedDelay Scheduler berjalan pada:"+ LocalDateTime.now());
    }
    @Override
    // @Scheduled(cron = "0 42 6 * * ?")
    public void SchedulerCron(){
        System.out.println("3. cron Scheduler berjalan pada:"+ LocalDateTime.now());
    }
}
