package com.inspire7.myspringbootproject4.runner;

import com.inspire7.myspringbootproject4.config.CustomVO;
import com.inspire7.myspringbootproject4.properties.MyBootProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.function.Consumer;

@Component
@Order(2)
public class MyRunner implements ApplicationRunner {

    @Value("${myboot.name}")
    String myBootName;

    @Value("${myboot.age}")
    int myBootAge;

    @Autowired
    Environment environment;

    @Autowired
    MyBootProperties properties;

    @Autowired
    CustomVO customVO;

    //객체 생성
    Logger logger = LoggerFactory.getLogger(MyRunner.class);

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("Logger 구현 클래스명 = " + logger.getClass().getName());

        logger.debug("CustomerVO = {}", customVO);
        logger.debug("환경변수 myboot.name = {}", myBootName);
        logger.debug("환경변수 myboot.age = {}", myBootAge);
        logger.debug("환경변수 myboot.fullName = {}", environment.getProperty("myboot.fullName"));

        logger.info("MyBootProperties getName() = {}", properties.getFullName());
        logger.info("MyBootProperties getAge() = {}", properties.getAge());
        logger.info("server.port Program argument 확인 {}", args.containsOption("server.port"));

        Set<String> optionNames = args.getOptionNames();

        for (String name : optionNames) {
            System.out.println("name = " + name);
        }

        optionNames.forEach(new Consumer<String>() {
            @Override
            public void accept(String name) {
                System.out.println("inner class name = " + name);
            }
        });

        optionNames.forEach(name -> System.out.println(name));
        optionNames.forEach(System.out::println);
    }
}
