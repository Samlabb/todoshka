package org.example.todo.Service;

import org.example.todo.DTO.TaskDTO;
import org.example.todo.Entity.Task;
import org.example.todo.Repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public TaskDTO convertToDTO(Task task) {
        TaskDTO dto = new TaskDTO(task.getId(), task.getTitle(), task.isCompleted());
        dto.setPriority(task.getPriority());
        dto.setDeadline(task.getDeadline());
        dto.setDescription(task.getDescription());
        return dto;
    }

    public List<Task> getFilteredTasks(String priority, String sort, String search) {
        List<Task> allTasks = taskRepository.findAll();
        List<Task> filtered = new ArrayList<>();
        for (Task task : allTasks) {
            boolean matchPriority = (priority == null || priority.isEmpty()) ||
                    (task.getPriority() != null && task.getPriority().equalsIgnoreCase(priority));
            boolean matchSearch = (search == null || search.isEmpty()) ||
                    (task.getTitle() != null && task.getTitle().toLowerCase().contains(search.toLowerCase()));
            if (matchPriority && matchSearch) {
                filtered.add(task);
            }
        }
        if (sort != null && sort.equalsIgnoreCase("deadline")) {
            filtered.sort(Comparator.comparing(Task::getDeadline, Comparator.nullsLast(Comparator.naturalOrder())));
        }
        return filtered;
    }

    public Task convertToEntity(TaskDTO dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setCompleted(dto.isCompleted());
        return task;
    }
}
