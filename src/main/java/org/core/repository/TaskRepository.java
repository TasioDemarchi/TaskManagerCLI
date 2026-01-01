package org.core.repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.core.model.Task;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Arrays.stream;

public class TaskRepository {

    List<Task> taskList = new ArrayList<>();

    public Task createTask(String description){
        Task newTask = new Task(generateId(), description, false);
        taskList.add(newTask);
        return newTask;
    }

    public List<Task> findAllTasks(){
        return taskList;
    }

    public Task findTaskById(int id){
        return taskList.stream().filter(t -> t.id().equals(id)).findAny().get();
    }

    public Task completeTask(Task prevTask){
        Task completeTask = prevTask.markAsComplete();
        //.filter() crea una nueva lista segun las condiciones -> Mal para este caso
        //.map() altera la lista original segun la condicione, no elimina el resto de datos -> bien
        taskList = taskList.stream().map(t -> t.id().equals(prevTask.id()) ? completeTask : t).collect(Collectors.toList());
        return completeTask;

    }


    private int generateId(){
        if (taskList.isEmpty()){
            return 0;
        }
        // TODO - Entender .reduce()
        Optional<Integer> newId = taskList.stream().reduce((first, second) -> second).get().id().describeConstable();
        return newId.get()+1;
    }


}
