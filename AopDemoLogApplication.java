package com.intern.aopDemoLog;

import com.intern.aopDemoLog.Service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AopDemoLogApplication implements CommandLineRunner {
 @Autowired
 private Service s;
	public static void main(String[] args) {
		SpringApplication.run(AopDemoLogApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
      s.doSomething();
    }
}





