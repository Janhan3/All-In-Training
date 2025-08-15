package com.task.User_Task.DTO;

public class CommentDTO {
    private String text;

    public CommentDTO(String text) {
        this.text = text;
    }

    public CommentDTO() {
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}


