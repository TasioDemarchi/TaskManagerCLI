package org.core.service;

import org.core.model.Task;
import org.core.repository.TaskRepository;

import java.util.List;

public class TaskService {

    TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void createTask(String description){
        taskRepository.createTask(description);
    }

    public List<Task> listTask(){
        return taskRepository.findAllTasks();
}

    public void completeTask(int id){
        taskRepository.completeTask(taskRepository.findTaskById(id));
    }


}
