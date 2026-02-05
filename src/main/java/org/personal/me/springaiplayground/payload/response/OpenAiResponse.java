package org.personal.me.springaiplayground.payload.response;

import lombok.Getter;
import lombok.Setter;
import org.personal.me.springaiplayground.payload.request.OpenAiRequest;

import java.util.List;

@Getter
@Setter
public class OpenAiResponse {
    private List<Choice> choices;

    @Getter
    @Setter
    public static class Choice {
        private OpenAiRequest.Message message;
    }
}
