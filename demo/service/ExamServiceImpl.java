package com.example.demo.service;

import java.util.*;

import com.example.demo.dao.*;
import com.example.demo.dto.*;

public class ExamServiceImpl implements ExamService {

    Scanner sc = new Scanner(System.in);
    ExamDao dao = new ExamDaoImpl();

    public void addQuestion() {

        Question q = new Question();

        System.out.println("Enter Question:");
        q.setQuestionText(sc.nextLine());

        System.out.println("A:");
        q.setOptionA(sc.nextLine());

        System.out.println("B:");
        q.setOptionB(sc.nextLine());

        System.out.println("C:");
        q.setOptionC(sc.nextLine());

        System.out.println("D:");
        q.setOptionD(sc.nextLine());

        System.out.println("Correct Answer:");
        q.setCorrectAnswer(sc.nextLine());

        dao.addQuestion(q);
    }

    public void updateQuestion() {

        System.out.println("Enter Question ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter New Question:");
        String text = sc.nextLine();

        dao.updateQuestion(id, text);
    }

    public void viewQuestions() {

        List<Question> list = dao.getAllQuestions();

        for (Question q : list) {
            System.out.println("\n" + q.getQuestionId() + ". " + q.getQuestionText());
            System.out.println("A. " + q.getOptionA());
            System.out.println("B. " + q.getOptionB());
            System.out.println("C. " + q.getOptionC());
            System.out.println("D. " + q.getOptionD());
        }
    }

    public void registerUser() {

        Member m = new Member();

        System.out.println("Enter Name:");
        m.setName(sc.nextLine());

        System.out.println("Enter Email:");
        m.setEmail(sc.nextLine());

        dao.registerMember(m);
    }

    public void giveExam() {

        List<Question> list = dao.getAllQuestions();
        int score = 0;

        for (Question q : list) {

            System.out.println("\n" + q.getQuestionText());
            System.out.println("A. " + q.getOptionA());
            System.out.println("B. " + q.getOptionB());
            System.out.println("C. " + q.getOptionC());
            System.out.println("D. " + q.getOptionD());

            System.out.print("Your Answer: ");
            String ans = sc.nextLine();

            if (ans.equalsIgnoreCase(q.getCorrectAnswer())) {
                score++;
            }
        }

        System.out.println("\n🎯 Your Score: " + score);
    }
}
