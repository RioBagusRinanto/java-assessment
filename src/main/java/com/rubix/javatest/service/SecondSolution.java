package com.rubix.javatest.service;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class SecondSolution {

    public void QuestionNumber2(){
        System.out.println("second question start -------------");
        Map<String, Object> valid = Map.of(
                "user", Map.of(
                        "name", "A",
                        "age", 30,
                        "roles", List.of("admin", "editor")
                )
        );
        System.out.println(secondQuest(valid));
        System.out.println("second question finish ------------");
    }

    public static boolean secondQuest(Object input) {

        if (input == null) return true;

        if (input instanceof String || input instanceof Number || input instanceof Boolean) {
            return true;
        }

        if (input instanceof Map<?, ?>) {
            Map<?, ?> map = (Map<?, ?>) input;
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (!(entry.getKey() instanceof String)) {
                    return false;
                }
                if (!secondQuest(entry.getValue())) {
                    return false;
                }
            }
            return true;
        }

        if (input instanceof List<?>) {
            List<?> list = (List<?>) input;
            for (Object elem : list) {
                if (!secondQuest(elem)) {
                    return false;
                }
            }
            return true;
        }

        return false;
    }
}
