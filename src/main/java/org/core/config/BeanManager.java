package org.core.config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BeanManager {

    private static ApplicationContext applicationContext;

    public static void start(){
        if (applicationContext == null){
            applicationContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        }
    }

    public static <T> T getBean(Class<T> beanName){
        return applicationContext.getBean(beanName);
    }

}
