
package org.example.service;

import dev.langchain4j.model.chat.ChatModel;
import org.springframework.stereotype.Service;

@Service
public class SummarizerService {

    private final ChatModel chatModel;

    public SummarizerService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }


    public String summarize(String text, int wordCount) {

        String prompt = """
            You are an expert text summarizer.

            Summarize the following text in approximately %d words.

            Important instructions:
            1. Keep the most important information.
            2. Use simple and clear language.
            3. Do not add information that is not present
               in the original text.
            4. Try to stay close to the requested word count.

            Original Text:
            %s
            """.formatted(wordCount, text);

        return chatModel.chat(prompt);
    }

}
