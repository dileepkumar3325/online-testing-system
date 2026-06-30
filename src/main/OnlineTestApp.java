package main;

import java.util.Scanner;

import model.Result;
import service.LoginService;
import service.ResultService;
import service.TestService;

public class OnlineTestApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LoginService loginService = new LoginService();

        System.out.println("===== ONLINE TEST SYSTEM =====");

        System.out.print("Username : ");
        String username = sc.nextLine();

        System.out.print("Password : ");
        String password = sc.nextLine();

        boolean status =loginService.login(username, password);

        if(status) {

            System.out.println("\nLogin Successful");

            TestService testService =new TestService();

            int score =testService.startTest();

            Result result = new Result(score, testService.getTotalQuestions());

            ResultService resultService = new ResultService();

            resultService.displayResult(result);

        } else {

            System.out.println("Invalid Login");
        }

        sc.close();
    }
}