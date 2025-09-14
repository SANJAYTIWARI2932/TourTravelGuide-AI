package com.springAI.springAL.project.controller;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.springAI.springAL.project.entity.CricketResponse;
import com.springAI.springAL.project.entity.TourismResponse;
import com.springAI.springAL.project.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping
    public ResponseEntity<String> generateResponse(@RequestParam(value = "inputText") String inputText){

        String responseText=chatService.generateResponse(inputText);
        return ResponseEntity.ok(responseText);


    }


    @GetMapping("/cricketbot")
    public CricketResponse getCricketResponse(@RequestParam("inputText") String inputText) throws JsonProcessingException {
        return  chatService.generateCricketResponse(inputText);

    }

    @GetMapping("/tourisumbot")
    public TourismResponse getTourismResponse(@RequestParam("inputText") String inputText) throws JsonProcessingException {
        return chatService.generateTourismResponse(inputText);
    }


}
