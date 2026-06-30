package service;

import model.Result;

public class ResultService {

    public ResultService() {
    }

    public void displayResult(Result result) {

        System.out.println("\n===== RESULT =====");

        System.out.println("Score : "+ result.getScore()+ "/" + result.getTotalQuestions());

        if(result.getScore() >= 4) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
    }

    }