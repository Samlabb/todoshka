package org.example.todo.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "tasks")
@Getter
@Setter
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private boolean completed;
    private String description;
    private String priority;
    private LocalDate deadline;

    public Task(){}

    public Task(String title,String priority, String description, LocalDate deadline){
        this.title=title;
        this.completed=false;
        this.description = description;
        this.deadline = deadline;
        this.priority = priority;
    }

}
