package com.intern.aopDemoLog.Service;


import org.springframework.stereotype.Service;

@Service
public class Service {
    public void doSomething() {
        System.out.println("Heyy there i am doing something");
        try {
            Thread.sleep(2000);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
