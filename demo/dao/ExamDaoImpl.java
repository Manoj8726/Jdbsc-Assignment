package com.example.demo.dao;

import java.sql.*;
import java.util.*;

import com.example.demo.dto.*;
import com.example.demo.util.DBUtil;



public class ExamDaoImpl implements ExamDao {

    Connection con = DBUtil.getConnection();

    public void addQuestion(Question q) {

        try {
            String sql = "INSERT INTO Question VALUES (?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, q.getQuestionText());
            ps.setString(2, q.getOptionA());
            ps.setString(3, q.getOptionB());
            ps.setString(4, q.getOptionC());
            ps.setString(5, q.getOptionD());
            ps.setString(6, q.getCorrectAnswer());

            ps.executeUpdate();
            System.out.println("Question Added");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateQuestion(int id, String newText) {

        try {
            String sql = "UPDATE Question SET questionText=? WHERE questionId=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, newText);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Question Updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Question> getAllQuestions() {

        List<Question> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM Question";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Question q = new Question();

                q.setQuestionId(rs.getInt("questionId"));
                q.setQuestionText(rs.getString("questionText"));
                q.setOptionA(rs.getString("optionA"));
                q.setOptionB(rs.getString("optionB"));
                q.setOptionC(rs.getString("optionC"));
                q.setOptionD(rs.getString("optionD"));
                q.setCorrectAnswer(rs.getString("correctAnswer"));

                list.add(q);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public void registerMember(Member m) {

        try {
            String sql = "INSERT INTO Member(name,email) VALUES (?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, m.getName());
            ps.setString(2, m.getEmail());

            ps.executeUpdate();
            System.out.println(" User Registered");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
