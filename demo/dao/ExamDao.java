package com.example.demo.dao;

import java.util.List;
import com.example.demo.dto.*;

public interface ExamDao {

    void addQuestion(Question q);
    void updateQuestion(int id, String newText);
    List<Question> getAllQuestions();

    void registerMember(Member m);
}
