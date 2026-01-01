package org.core.vista;

import org.core.config.BeanManager;
import org.core.model.Task;
import org.core.service.TaskService;
import org.springframework.stereotype.Controller;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class TaskCLI {

    private Scanner scanner = new Scanner(System.in);
    private TaskService taskService ;
    String menu = """
                === TASK MANAGER CLI ===
                    --- MAIN MENU ---
                1. Create Task
                2. List Tasks
                3. Complete Task
                4. Exit
                
                """;

    public TaskCLI(TaskService taskService){
        this.taskService = taskService;
    }

    public void composerCLI(){
        boolean exit = true;
        do{
            System.out.println(menu);
            System.out.print("Option: ");
             int opt = scanner.nextInt();
            exit = taskServiceManager(opt);
        }while(!exit);
    }

    public boolean  taskServiceManager(int option){
         return switch(option){
            case 1 -> {
                createTask();
                yield false;
            }
            case 2 -> {
                listTasks();
                yield false;
            }
            case 3 -> {
                completeTask();
                yield false;
            }
            case 4 -> true;
            default -> {
                System.out.println("Invalid Option");
                yield false;
            }
        };
    }

    private void createTask(){
        try {
            System.out.println("\n=== CREATING TASK ===");
            System.out.print("Task Description: ");
            var description = scanner.next();
            taskService.createTask(description);
            System.out.println("\n\n");
        }catch (Exception ignored){

        }
    }

    private void listTasks(){
        System.out.println("\n=== LISTING TASK ===");
        List<Task> tasks = taskService.listTask();
        for(Task task : tasks){
            System.out.print("""
                    %s | %s | %b
                    """.formatted(task.id(),task.descripction(),task.isActive()));
        }
        System.out.println("\n\n");
    }

    private void completeTask(){
        System.out.println("=== COMPLETING TASK ===");
        System.out.print("ID of task to complete: ");
        var id = scanner.nextInt();
        taskService.completeTask(id);
        System.out.println("\n\n");
        listTasks();
    }
}
