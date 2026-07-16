package com.telusko.model;

import jakarta.persistence.*;

@Entity
public class AnswerTable {

    @Id
    @Column(name = "answer_id")
    private Integer id;
    private String answer;

    @ManyToOne(cascade = CascadeType.ALL)
    private QuestionTable questionTable;

    public AnswerTable() {
        System.out.println("Zero Param Constructor Of AnswerTable");
    }

    public QuestionTable getQuestionTable() {
        return questionTable;
    }

    public void setQuestionTable(QuestionTable questionTable) {
        this.questionTable = questionTable;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "AnswerTable{" +
                "id=" + id +
                ", answer='" + answer + '\'' +
                '}';
    }

}
