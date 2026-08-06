package com.example.language_service.controller;

import org.springframework.context.MessageSource;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/languages")
public class LanguageController {

    private final MessageSource messageSource;

    public LanguageController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @GetMapping
    public List<Map<String, String>> getSupportedLanguages() {
        return Arrays.asList(
                createLangMap("en", "English", "English"),
                createLangMap("hi", "Hindi", "हिन्दी"),
                createLangMap("or", "Odia", "ଓଡ଼ିଆ"),
                createLangMap("te", "Telugu", "తెలుగు"),
                createLangMap("gu", "Gujarati", "ગુજરાતી"),
                createLangMap("pa", "Punjabi", "ਪੰਜਾਬੀ")
        );
    }

    @GetMapping("/greeting")
    public String getGreeting(@RequestHeader(name = "Accept-Language", required = false) Locale locale) {
        if (locale == null) {
            locale = Locale.ENGLISH;
        }
        return messageSource.getMessage("greeting", null, locale);
    }

    private Map<String, String> createLangMap(String code, String name, String nativeName) {
        Map<String, String> lang = new HashMap<>();
        lang.put("code", code);
        lang.put("name", name);
        lang.put("nativeName", nativeName);
        return lang;
    }
}
