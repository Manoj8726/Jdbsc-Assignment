package com.example.demo;
import java.util.*;
import com.example.demo.service.*;


public class ExamApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExamService service = new ExamServiceImpl();

        while (true) {

            System.out.println("MAIN MENU");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println(" ADMIN ");
                    System.out.println("1. Add Question");
                    System.out.println("2. Update Question");
                    System.out.println("3. View Questions");

                    int a = sc.nextInt();
                    sc.nextLine();

                    if (a == 1) service.addQuestion();
                    else if (a == 2) service.updateQuestion();
                    else if (a == 3) service.viewQuestions();
                    break;

                case 2:
                    System.out.println("USER");
                    System.out.println("1. Register");
                    System.out.println("2. Give Exam");

                    int u = sc.nextInt();
                    sc.nextLine();

                    if (u == 1) service.registerUser();
                    else if (u == 2) service.giveExam();
                    break;

                case 3:
                   
                    System.exit(0);
            }
        }
    }
}
