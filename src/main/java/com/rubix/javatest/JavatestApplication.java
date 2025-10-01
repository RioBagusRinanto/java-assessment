package com.rubix.javatest;

import com.rubix.javatest.service.FirstSolution;
import com.rubix.javatest.service.SecondSolution;
import com.rubix.javatest.service.ThirdSolution;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class JavatestApplication {


	public static void main(String[] args) {
//		SpringApplication.run(JavatestApplication.class, args);
        ApplicationContext context = SpringApplication.run(JavatestApplication.class, args);

        FirstSolution firstSolution = context.getBean(FirstSolution.class);
        SecondSolution secondSolution = context.getBean(SecondSolution.class);
        ThirdSolution thirdSolution = context.getBean(ThirdSolution.class);

        String[] words = {"i", "love", "leetcode", "i", "love", "coding"};
        int k = 2;

        System.out.println(firstSolution.firstQuest(words, k));
        secondSolution.QuestionNumber2();
        thirdSolution.QuestionNumber3();
	}
    
}
