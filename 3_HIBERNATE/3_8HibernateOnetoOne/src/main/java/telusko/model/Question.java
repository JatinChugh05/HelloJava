package telusko.model;

import jakarta.persistence.*;

@Entity
public class Question {

    @Id
    @Column(name = "question_id")
    private Integer id;
    private String question;

    /// Just like the Foreign key relation,here we have to achieve that using hibernate association by Java code
    /// similarly here we are establish the has a relationship ,bw two tables just like the foreign key

    @OneToOne(cascade = CascadeType.ALL) /// means one instance of answer should be mapped with one instance of question
    /// this cascade means that we know we have related the question table with the answer table and if we try executing
    /// any  query the changes will reflect in both the tables.
    private Answer answer;


    public Question() {
        System.out.println("Zero Param Constructor Of Question");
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

    public Answer getAnswer() {
        return answer;
    }

    public void setAnswer(Answer answer) {
        this.answer = answer;
    }

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", question='" + question + '\'' +
                ", answer=" + answer +
                '}';
    }
}
