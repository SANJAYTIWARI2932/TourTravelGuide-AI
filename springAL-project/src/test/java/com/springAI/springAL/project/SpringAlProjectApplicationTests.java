package com.springAI.springAL.project;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.springAI.springAL.project.entity.CricketResponse;
import com.springAI.springAL.project.entity.TourismResponse;
import com.springAI.springAL.project.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringAlProjectApplicationTests {

	@Autowired
	private ChatService chatService;

	@Test
	void contextLoads() throws JsonProcessingException {

		//CricketResponse cricketResponse = chatService.generateCricketResponse("Who is sachine explain 20 word");
		//System.out.println(cricketResponse);

		TourismResponse bestPlaceIsNainital = chatService.generateTourismResponse("best place is nainital 20 word");
		System.out.println(bestPlaceIsNainital);

	}

}
