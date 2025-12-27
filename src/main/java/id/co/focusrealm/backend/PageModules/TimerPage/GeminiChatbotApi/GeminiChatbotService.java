package id.co.focusrealm.backend.PageModules.TimerPage.GeminiChatbotApi;

import id.co.focusrealm.backend.PageModules.TimerPage.GeminiChatbotApi.dto.request.RequestChatBot;
import id.co.focusrealm.backend.PageModules.TimerPage.GeminiChatbotApi.dto.response.ResponseChatBot;
import lombok.extern.slf4j.Slf4j;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;

@Service
@Slf4j
public class GeminiChatbotService {

    @Value("${gemini.chatbot.key}")
    private String API_KEY;

    @Value("${gemini.chatbot.endpoint}")
    private String GEMINI_URL;

    @Value("${gemini.chatbot.messageholder}")
    private String messageHolder;

    public ResponseChatBot userChat(RequestChatBot requestChatBot) throws IOException {
        OkHttpClient client = new OkHttpClient();
        ResponseChatBot responseChatBot = new ResponseChatBot();

        String API_URL = GEMINI_URL + "?key=" + API_KEY;

        String requestBody = """
        {
            "contents": [{
                "parts": [{
                    "text": "%s"
                }]
            }]
        }
        """.formatted(messageHolder + requestChatBot.getUserMessage());

        log.info(messageHolder);

        Request request = new Request.Builder()
                .url(API_URL)
                .post(RequestBody.create(
                        requestBody,
                        MediaType.parse("application/json")
                ))
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful()) {
                responseChatBot.setUserResponse(extractText(response.body().string()));
                responseChatBot.setErrorCode("200");
                responseChatBot.setErrorMessage("Success");
                return responseChatBot;
            } else {
                responseChatBot.setErrorCode("400");
                responseChatBot.setErrorMessage("Failed");
                throw new IOException("Unexpected code " + response);
            }
        }
    }

    public String extractText(String responseJson) {
        JSONObject jsonObject = new JSONObject(responseJson);
        JSONArray candidatesArray = jsonObject.getJSONArray("candidates");
        JSONObject firstCandidateObject = candidatesArray.getJSONObject(0);
        JSONObject content = firstCandidateObject.getJSONObject("content");
        JSONArray parts = content.getJSONArray("parts");
        JSONObject firstPart = parts.getJSONObject(0);
        return firstPart.getString("text");
    }


}
