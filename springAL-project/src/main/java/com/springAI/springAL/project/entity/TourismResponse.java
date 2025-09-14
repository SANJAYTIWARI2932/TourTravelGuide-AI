package com.springAI.springAL.project.entity;

import lombok.Data;

@Data
public class TourismResponse {

    private String content;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
