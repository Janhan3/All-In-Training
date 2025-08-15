package com.task.User_Task.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.Range;

@Entity
@Table(name = "comment")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "comment_id")
    private long id;
    @Column(name = "text")
    @Size(max = 10000)
    private String text;
    // todo: ManyToOne kullanacak
    @ManyToOne
    @JoinColumn(name = "task_id")
    @JsonBackReference(value = "task-comment")
    private Task task;
    // todo: ManyToOne kullanacak
    @ManyToOne()
    @JsonBackReference(value = "user-comment")
    @JoinColumn(name = "user_id")
    private User user;

    public Comment() {
    }

    public Comment(long id, String text, Task task, User user) {
        this.id = id;
        this.text = text;
        this.task = task;
        this.user = user;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
