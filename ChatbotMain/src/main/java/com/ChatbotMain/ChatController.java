package com.ChatbotMain;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class ChatController {

    @Autowired
    private ChatbotService chatbotService;

    // Serve index.html from /static automatically
    /*@GetMapping("/")
    public String home() {
        return "index"; // Spring will serve src/main/resources/static/index.html
    }*/

    // Chatbot response endpoint
    @GetMapping("/chat")
    @ResponseBody
    public String chat(@RequestParam String msg) {
        return chatbotService.getResponse(msg);
    }
}
