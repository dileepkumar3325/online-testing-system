package service;


import model.Question;
import java.util.ArrayList;
import java.util.Scanner;

public class TestService {

    public int startTest() {

        ArrayList<Question> questions = new ArrayList<>();

        questions.add(new Question(
                1,
                "Java is a ?",
                "Language",
                "Database",
                "Browser",
                "Operating System",
                1));

        questions.add(new Question(
                2,
                "JVM stands for ?",
                "Java Virtual Machine",
                "Java Variable Method",
                "Joint Virtual Machine",
                "None",
                1));

        questions.add(new Question(
                3,
                "Which package contains Scanner class?",
                "java.io",
                "java.lang",
                "java.util",
                "java.net",
                3));
        questions.add(new Question(
                4,
                "Which keyword is used to create an object?",
                "class",
                "new",
                "static",
                "void",
                2));
        questions.add(new Question(
                5,
                "Which package contains ArrayList?",
                "java.io",
                "java.net",
                "java.util",
                "java.lang",
                3));
        questions.add(new Question(
                6,
                "Which loop executes at least once?",
                "for",
                "while",
                "do while",
                "foreach",
                3));

        Scanner sc = new Scanner(System.in);

        int score = 0;

        for (Question q : questions) {

            System.out.println("\nQuestion " + q.getId());
            System.out.println(q.getQuestion());

            System.out.println("1. " + q.getOption1());
            System.out.println("2. " + q.getOption2());
            System.out.println("3. " + q.getOption3());
            System.out.println("4. " + q.getOption4());

            System.out.print("Enter Answer: ");
            int answer = sc.nextInt();

            if(answer == q.getCorrectAnswer()) {
                score++;
            }
        }

        return score;
    }

    public int getTotalQuestions() {
        return 6;
    }
}
