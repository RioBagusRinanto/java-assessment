package com.rubix.javatest;

import com.rubix.javatest.service.FirstSolution;
import com.rubix.javatest.service.FourthSolution;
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
        FourthSolution fourthSolution = context.getBean(FourthSolution.class);

        firstSolution.QuestionNumber1();
        secondSolution.QuestionNumber2();
        thirdSolution.QuestionNumber3();
        fourthSolution.QuestionNumber4();
	}

}
