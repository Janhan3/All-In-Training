package com.task.User_Task.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "category")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private long id;
    @Size(max = 64)
    @Column(name = "category_name")
    private String categoryName;
    //todo: OneToOne olacak
    @OneToOne(mappedBy="category")
    @JoinColumn(name = "task_id")
    @JsonManagedReference("category-task")
    private Task task;

    public Category() {
    }

    public Category(long id, String categoryName, Task task) {
        this.id = id;
        this.categoryName = categoryName;
        this.task = task;
    }

    public Category(String categoryName) {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }
}
