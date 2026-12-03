package com.example.supportapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;

public class ContactResponseData {

    private Integer id;

    @JsonProperty("created_at")
    private LocalDateTime createdAt;

    public ContactResponseData(Integer id, LocalDateTime createdAt) {
        this.id = id;
        this.createdAt = createdAt;
    }

    public Integer getId() { return id; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
