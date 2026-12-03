package com.example.supportapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FaqResponse {

    private Integer id;
    private String question;
    private String answer;

    @JsonProperty("order_number")
    private Integer orderNumber;

    public FaqResponse(Integer id, String question, String answer, Integer orderNumber) {
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.orderNumber = orderNumber;
    }

    public Integer getId() { return id; }
    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }
    public Integer getOrderNumber() { return orderNumber; }
}
