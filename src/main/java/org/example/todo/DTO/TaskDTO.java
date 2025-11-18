package org.example.todo.DTO;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class TaskDTO {
    private Long id;
    private String title;
    private boolean completed;
    private String priority;
    private LocalDate deadline;
    private String description;
    public TaskDTO(){}
    public TaskDTO(Long id, String title, boolean completed){
        this.id=id;
        this.title=title;
        this.completed=completed;
    }
}
