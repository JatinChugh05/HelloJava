package com.telusko.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class QuestionTable {

    @Id
    @Column(name = "question_id")
    private Integer id;
    private String question;

    /// As we know that one object has to be mapped with multiple Objects,Eg -> One question has many answers ,similarly
    /// now here we want the collection of AnswerTable objects to be mapped with the single Question object,to achieve
    /// One-to-Many Relation.

    @OneToMany(cascade = CascadeType.ALL )
    private List<AnswerTable> answerlist;

    public QuestionTable() {
        System.out.println("Zero Param Constructor of QuestionTable");
    }

    @Override
    public String toString() {
        return "QuestionTable{" +
                "id=" + id +
                ", question='" + question + '\'' +
                ", answerlist=" + answerlist +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<AnswerTable> getAnswerlist() {
        return answerlist;
    }

    public void setAnswerlist(List<AnswerTable> answerlist) {
        this.answerlist = answerlist;
    }
}
