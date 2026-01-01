package org.core;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.core.config.BeanManager;
import org.core.model.Task;
import org.core.repository.TaskRepository;
import org.core.vista.TaskCLI;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) throws JsonProcessingException {

        BeanManager.start();

        TaskCLI taskCLI = BeanManager.getBean(TaskCLI.class);

        taskCLI.composerCLI();
    }
}