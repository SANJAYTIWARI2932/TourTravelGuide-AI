package com.springAI.springAL.project.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.springAI.springAL.project.entity.CricketResponse;
import com.springAI.springAL.project.entity.TourismResponse;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private ChatModel chatModel;

    public ChatService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }


    public String generateResponse(String inputText) {

        String response = chatModel.call(inputText);
        return response;
    }


    //cricket bot

    public CricketResponse generateCricketResponse(String inputText) throws JsonProcessingException {

        String promptString="As a cricket expert. Answer this question: " + inputText+ ", " +
                " If the above questions is not related to cricket." +
                "saying this question is out of context " +
                "Give a plain JSON response that must contain 'content' as key and your response as value" +
                "Only return a valid JSON without code blocks or additonal formatting";


        // ✅ Limit max tokens to 100
        Prompt prompt = new Prompt(
                promptString,
                OpenAiChatOptions.builder()
                        .model("deepseek/deepseek-chat-v3.1:free")
                        .maxTokens(50)
                        .temperature(0.3) // Optional: balance randomness
                        .build()
        );

        ChatResponse cricketResponse = chatModel.call(prompt);

        //get content As a string
        String responseString = cricketResponse.getResult().getOutput().getText();

        //string convet into JSON object use mapper
        ObjectMapper mapper=new ObjectMapper();
        CricketResponse cricketResponse1 = mapper.readValue(responseString, CricketResponse.class);


        return cricketResponse1;

    }


    //Tourism chatbot

    public TourismResponse generateTourismResponse(String inputText) throws JsonProcessingException {

        String promptString = "You are a helpful tourism expert. Answer the following question about travel: "
                + inputText + ". "
                + "If the question is not related to tourism, say 'This question is out of context'. "
                + "Give a plain JSON response with 'content' as the key and your answer as the value. "
                + "Return only valid JSON without code blocks or extra formatting.";

        // Prepare prompt
        Prompt prompt = new Prompt(
                promptString,
                OpenAiChatOptions.builder()
                        .model("deepseek/deepseek-chat-v3.1:free")
                        .maxTokens(100)
                        .temperature(0.3) // Slightly creative
                        .build()
        );

        // Call model
        ChatResponse aiResponse = chatModel.call(prompt);

        // Extract plain text
        String responseString = aiResponse.getResult().getOutput().getText().trim();


        // Convert into JSON object
        ObjectMapper mapper = new ObjectMapper();
        TourismResponse tourismResponse = mapper.readValue(responseString, TourismResponse.class);

        return tourismResponse;
    }


}
