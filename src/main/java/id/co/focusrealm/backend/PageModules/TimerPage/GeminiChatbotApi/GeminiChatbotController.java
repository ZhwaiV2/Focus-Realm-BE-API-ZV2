package id.co.focusrealm.backend.PageModules.TimerPage.GeminiChatbotApi;

import id.co.focusrealm.backend.PageModules.TimerPage.GeminiChatbotApi.dto.request.RequestChatBot;
import id.co.focusrealm.backend.PageModules.TimerPage.GeminiChatbotApi.dto.response.ResponseChatBot;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@Slf4j
@RequestMapping("/gemini")
public class GeminiChatbotController {

    @Autowired
    private GeminiChatbotService geminiService;

    @PostMapping("/chatbot")
    public @ResponseBody ResponseChatBot geminiChatbot(@RequestBody RequestChatBot requestChatBot) {
        try {
            return geminiService.userChat(requestChatBot);
        } catch (Exception e) {
            log.error("Error At geminiChatbotController geminiChatBot");
            throw new RuntimeException(e);
        }
    }

}

