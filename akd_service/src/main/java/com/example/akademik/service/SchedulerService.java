package com.example.akademik.service;

public  interface SchedulerService {
    void SchedulerFixedRate();
    void SchedulerFixedDelay(); 
    void SchedulerCron();
}
