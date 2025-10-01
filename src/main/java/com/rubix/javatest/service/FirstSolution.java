package com.rubix.javatest.service;


import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class FirstSolution {
    public List<String> firstQuest(String[] words, int k) {
        Map<String, Integer> freqMap = new HashMap<>();
        for (String w : words) {
            freqMap.put(w, freqMap.getOrDefault(w, 0) + 1);
        }

        PriorityQueue<String> heap = new PriorityQueue<>((a, b) -> {
            int freqCompare = freqMap.get(b) - freqMap.get(a);
            if (freqCompare == 0) {
                return a.compareTo(b);
            }
            return freqCompare;
        });

        heap.addAll(freqMap.keySet());

        List<String> result = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            result.add(heap.poll());
        }
        return result;
    }

}
