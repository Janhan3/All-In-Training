package com.task.User_Task.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

@Entity
@Table(name = "task")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "task_id")
    private long id;
    @Size(max = 128)
    @Column(name = "title")
    private String title;
    @Size(max = 1024)
    @Column(name = "description")
    private String description;
    @Size(min = 0, max = 1)
    @Column(name = "completed")
    private boolean completed;
    @OneToOne
    @JoinColumn(name = "category_id")
    @JsonBackReference(value= "category-task")
    private Category category;
    @ManyToOne()
    @JsonBackReference(value = "user-task")
    @JoinColumn(name = "user_id")
    private User user;
    @OneToMany(mappedBy = "task")
    private List<Comment> comment;

    public Task() {
    }

    public Task(long id, String title, String description, boolean completed, Category category, User user, List<Comment> comment) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.category = category;
        this.user = user;
        this.comment = comment;
    }

    public Task(String title, String description, Boolean completed) {
    }

    public Task(String title, String description, boolean completed) {
        this.title = title;
        this.description = description;
        this.completed = completed;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Comment> getComment() {
        return comment;
    }

    public void setComment(List<Comment> comment) {
        this.comment = comment;
    }
}