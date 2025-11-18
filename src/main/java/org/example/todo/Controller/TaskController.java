package org.example.todo.Controller;

import java.util.ArrayList;
import java.util.List;

import org.example.todo.DTO.TaskDTO;
import org.example.todo.Entity.Task;
import org.example.todo.Service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<List<TaskDTO>> getAllTasks(@RequestParam(required = false) String priority, @RequestParam(required = false) String sort, @RequestParam(required = false) String search) {
        List<Task> tasks = taskService.getFilteredTasks(priority, sort, search);
        List<TaskDTO> taskDTOS = new ArrayList<>();
        for (Task task : tasks) {
            taskDTOS.add(taskService.convertToDTO(task));
        }
        return ResponseEntity.ok(taskDTOS);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        Task saveTask = taskService.saveTask(task);
        return ResponseEntity.ok(saveTask);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task taskDetails) {
        return taskService.getTaskById(id)
                .map(task -> {
                    if (taskDetails.getTitle() != null) task.setTitle(taskDetails.getTitle());
                    task.setCompleted(taskDetails.isCompleted());
                    task.setPriority(taskDetails.getPriority());
                    task.setDeadline(taskDetails.getDeadline());
                    task.setDescription(taskDetails.getDescription());
                    Task updated = taskService.saveTask(task);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        if (taskService.getTaskById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            taskService.deleteTask(id);
            return ResponseEntity.noContent().build();
        }
    }
}
