package com.rubix.javatest.service;

import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class FourthSolution {

    public static void countWords(String text) {

        text = text.toLowerCase().replaceAll("[^a-z\\s]", "");

        String[] words = text.split("\\s+");

        Map<String, Integer> wordCount = new LinkedHashMap<>();
        for (String word : words) {
            if (!word.isEmpty()) {
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
            }
        }

        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }

    public void QuestionNumber4(){
        System.out.println("question number 4 start ----------");
        String input = "This is a test. This is only a test";
        countWords(input);
        System.out.println("question number 4 finish ---------");
    }
}
