
package org.example;

import org.example.service.SummarizerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final SummarizerService summarizerService;

    public HomeController(SummarizerService summarizerService) {
        this.summarizerService = summarizerService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }



    @PostMapping("/summarize")
    public String summarize(
            @RequestParam("text") String text,
            @RequestParam("wordCount") int wordCount,
            Model model) {

        if (text == null || text.isBlank()) {
            model.addAttribute("error", "Please enter some text first.");
            model.addAttribute("originalText", text);
            model.addAttribute("wordCount", wordCount);
            return "index";
        }

        try {

            String summary = summarizerService.summarize(text, wordCount);

            model.addAttribute("originalText", text);
            model.addAttribute("summary", summary);
            model.addAttribute("wordCount", wordCount);

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "Sorry! AI service is temporarily unavailable. Please try again later."
            );

            model.addAttribute("originalText", text);
            model.addAttribute("wordCount", wordCount);
        }

        return "index";
    }


}
