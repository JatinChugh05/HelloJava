package com.telusko.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import com.telusko.model.AnswerTable;
import com.telusko.model.QuestionTable;

import java.util.ArrayList;
import java.util.List;

public class LaunchStandardApp {

    public static void main(String[] args) {

        Configuration config = null;
        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;
        Boolean flag = false;

        config = new Configuration();

        config.configure();

        sessionFactory = config.buildSessionFactory();

        session = sessionFactory.openSession();

        /// creating the objects to be inserted

        QuestionTable q1 = new QuestionTable();
        q1.setId(1);
        q1.setQuestion("What is Hibernate");

        AnswerTable answer1 = new AnswerTable();
        answer1.setId(1);
        answer1.setAnswer("Hibernate is an OMR Framework");
        /// now we have to set the question for this answer
        answer1.setQuestionTable(q1);

        AnswerTable answer2 = new AnswerTable();
        answer2.setId(2);
        answer2.setAnswer("Hibernate is an implementation of JPA");
        answer2.setQuestionTable(q1);

        List<AnswerTable> answers = new ArrayList<>();
        answers.add(answer1);
        answers.add(answer2);

        q1.setAnswerlist(answers) ;

        /// retrieving data

        QuestionTable question = session.get(QuestionTable.class,1);
        System.out.println(question.getQuestion());

        /// to get the answers as well we can do that

        for(AnswerTable answer : question.getAnswerlist()){
            System.out.println(answer.getAnswer());
        }


         try {
//            /// Step 5 -> For non-SELECT methods we have to begin the Transaction within session ///
//            transaction = session.beginTransaction();
//
//            /// Step 6 -> now i, want to insert the entire object ///
//            session.persist(q1);
//            flag = true;
          }
        catch (HibernateException e){
            e.printStackTrace();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        finally {

            if(flag == true){
                /// Step 7 -> Performing Transaction Operations ///
                transaction.commit();
            }
            else{
                transaction.rollback();
            }

            /// Step 8 -> Close the Session ///
            session.close();
            sessionFactory.close();
        }

    }
}

/// Hibernate One-to-Many Mapping (Complete Explanation)
/// Step 1: What is One-to-Many?
///
/// One object of one entity is associated with multiple objects of another entity.
///
/// Example:
///
/// One Question
///       |
///       |------> Answer 1
///       |
///       |------> Answer 2
///       |
///       |------> Answer 3
///
/// Real-life examples:
///
/// One Customer → Many Orders
/// One Department → Many Employees
/// One Teacher → Many Students
/// One Question → Many Answers
/// Step 2: Your Java Classes
///
/// Your QuestionTable contains:
///
/// @OneToMany(cascade = CascadeType.ALL)
/// private List<AnswerTable> answerlist;
///
/// Notice something important.
///
/// Earlier in One-to-One we had
///
/// private Answer answer;
///
/// Now we have
///
/// private List<AnswerTable> answerlist;
///
/// Why?
///
/// Because one Question can store many Answer objects, not just one.
///
/// Think of it like this:
///
/// Question
///
/// id = 1
/// question = "What is Hibernate?"
///
/// answerlist
///       |
///       +------------+
///       |            |
///       ▼            ▼
///    Answer1      Answer2
/// Step 3: Creating Objects
///
/// Your code:
///
/// QuestionTable q1 = new QuestionTable();
///
/// AnswerTable answer1 = new AnswerTable();
///
/// AnswerTable answer2 = new AnswerTable();
///
/// Memory:
///
/// Question q1
///
/// id = 1
/// question = "What is Hibernate?"
///
/// answerlist = null
///
/// and
///
/// Answer1
///
/// id = 1
/// answer = ORM Framework
/// questionTable = null
/// Answer2
///
/// id = 2
/// answer = Implementation of JPA
/// questionTable = null
///
/// Notice that nothing is connected yet.
///
/// Step 4: Why do we write?
/// answer1.setQuestionTable(q1);
/// answer2.setQuestionTable(q1);
///
/// This is exactly the same concept as One-to-One.
///
/// You are passing the reference of q1.
///
/// After this,
///
/// Answer1
/// -------------------
///
/// id = 1
///
/// questionTable
///       |
///       ▼
/// Question q1
///
/// Similarly,
///
/// Answer2
/// -------------------
///
/// id = 2
///
/// questionTable
///       |
///       ▼
/// Question q1
///
/// No object is copied.
///
/// Only the reference is copied.
///
/// Step 5: Then why create a List?
///
/// You wrote
///
/// List<AnswerTable> answers = new ArrayList<>();
///
/// answers.add(answer1);
/// answers.add(answer2);
///
/// Memory becomes
///
/// answers List
///
/// index 0 --------> Answer1
///
/// index 1 --------> Answer2
///
/// Again,
///
/// the list stores references.
///
/// It does NOT copy objects.
///
/// Step 6: Why do we write
/// q1.setAnswerlist(answers);
///
/// Exactly the same concept.
///
/// You are passing the reference of the List object.
///
/// After this
///
/// Question q1
///
/// answerlist
///       |
///       ▼
///
/// List
///
/// 0 ---> Answer1
///
/// 1 ---> Answer2
///
/// Now Question knows
///
/// "These two answers belong to me."
///
/// Step 7: Then why do we also write
/// answer1.setQuestionTable(q1);
///
/// answer2.setQuestionTable(q1);
///
/// This is probably the biggest doubt.
///
/// Many students ask:
///
/// Didn't we already do
///
/// q1.setAnswerlist(answers);
///
/// Then why do this?
///
/// Answer:
///
/// Because Java objects don't automatically update each other.
///
/// Suppose you only do
///
/// q1.setAnswerlist(answers);
///
/// Memory
///
/// Question
///
/// answerlist
///
/// ↓
///
/// Answer1
///
/// Answer2
///
/// But
///
/// Answer1
///
/// questionTable = null
///
/// Answer1 has NO IDEA which Question it belongs to.
///
/// Similarly
///
/// Answer2
///
/// questionTable = null
///
/// Therefore we also do
///
/// answer1.setQuestionTable(q1);
///
/// answer2.setQuestionTable(q1);
///
/// Now both sides know each other.
///
/// This is called a bidirectional relationship.
///
/// Question
///     |
///     ▼
/// Answer1
///
/// ▲
/// |
/// Question
///
/// Both sides are connected.
///
/// Step 8: Why do we need @ManyToOne?
///
/// You asked this earlier.
///
/// Suppose you write
///
/// private QuestionTable questionTable;
///
/// Hibernate says
///
/// I don't know how to store this object.
///
/// Should I convert it to
///
/// VARCHAR ?
///
/// INT ?
///
/// DATE ?
///
/// BLOB ?
///
/// Impossible.
///
/// Then we write
///
/// @ManyToOne
/// @JoinColumn(name="question_id")
/// private QuestionTable questionTable;
///
/// Now Hibernate understands
///
/// This is NOT a normal object.
///
/// It is a relationship.
///
/// Store only the foreign key.
///
/// Step 9: What does Hibernate store?
///
/// Suppose
///
/// Question
///
/// id = 1
///
/// and
///
/// Answer1
///
/// id = 1
/// Answer2
///
/// id = 2
///
/// Database becomes
///
/// Question Table
/// question_id	question
/// 1	What is Hibernate?
/// Answer Table
/// answer_id	answer	question_id
/// 1	ORM Framework	1
/// 2	Implementation of JPA	1
///
/// Notice
///
/// question_id
///
/// This is the Foreign Key.
///
/// Step 10: Why only ONE Foreign Key column?
///
/// This is exactly the doubt you asked.
///
/// Many beginners think
///
/// question_id1
///
/// question_id2
///
/// question_id3
///
/// NO.
///
/// There is only ONE column.
///
/// question_id
///
/// Its value repeats.
///
/// Answer1
///
/// question_id = 1
///
/// Answer2
///
/// question_id = 1
///
/// Both answers belong to Question 1.
///
/// Step 11: What happens during persist?
///
/// You write
///
/// session.persist(q1);
///
/// Hibernate sees
///
/// Question
///
/// ↓
///
/// List
///
/// ↓
///
/// Answer1
///
/// Answer2
///
/// Because of
///
/// cascade = CascadeType.ALL
///
/// Hibernate also saves
///
/// Answer1
///
/// Answer2
///
/// without calling
///
/// session.persist(answer1);
///
/// session.persist(answer2);
/// Step 12: What happens while fetching?
///
/// Suppose
///
/// QuestionTable q = session.get(QuestionTable.class,1);
///
/// Hibernate fetches
///
/// Question
///
/// id = 1
///
/// Then it sees
///
/// @OneToMany
///
/// It asks
///
/// Which answers belong to Question 1?
///
/// So internally it executes something conceptually like
///
/// SELECT *
/// FROM AnswerTable
/// WHERE question_id = 1;
///
/// Database returns
///
/// Answer1
///
/// Answer2
///
/// Hibernate creates
///
/// Answer object
///
/// Answer object
///
/// Creates a List
///
/// List
///
/// ↓
///
/// Answer1
///
/// ↓
///
/// Answer2
///
/// Internally does
///
/// q.setAnswerlist(list);
///
/// You never write this.
///
/// Hibernate does it.



/// Excellent question! This is actually the next concept you should understand.
///
/// First, let's recall what bidirectional means.
///
/// Bidirectional Mapping
///
/// Both classes know about each other.
///
/// // QuestionTable
///
/// @OneToMany(mappedBy = "questionTable")
/// private List<AnswerTable> answerlist;
///
/// and
///
/// // AnswerTable
///
/// @ManyToOne
/// @JoinColumn(name = "question_id")
/// private QuestionTable questionTable;
///
/// Memory:
///
/// Question
///    │
///    ▼
/// List
///    │
///    ▼
/// Answer1
///    ▲
///    │
/// Question
/// Question knows its Answers.
/// Answer knows its Question.
///
/// That's why it's called bidirectional.
///
/// Unidirectional Mapping
///
/// Now suppose you don't want Answer to know anything about Question.
///
/// Then simply remove:
///
/// private QuestionTable questionTable;
///
/// along with
///
/// @ManyToOne
/// @JoinColumn(...)
///
/// Your AnswerTable becomes:
///
/// @Entity
/// public class AnswerTable {
///
///     @Id
///     private Integer id;
///
///     private String answer;
///
/// }
///
/// Now only Question knows about Answer.
///
/// @Entity
/// public class QuestionTable {
///
///     @Id
///     private Integer id;
///
///     private String question;
///
///     @OneToMany(cascade = CascadeType.ALL)
///     private List<AnswerTable> answerlist;
///
/// }
///
/// Memory becomes:
///
/// Question
///    │
///    ▼
/// List
///    │
///    ├────► Answer1
///
///    ├────► Answer2
///
///    └────► Answer3
///
/// Notice something.
///
/// Can Answer1 tell you which Question it belongs to?
///
/// ❌ No.
///
/// Because it has no field like
///
/// QuestionTable questionTable;
/// What can you do now?
///
/// You can do:
///
/// QuestionTable q = session.get(QuestionTable.class,1);
///
/// System.out.println(q.getAnswerlist());
///
/// ✅ Works.
///
/// But if you have:
///
/// AnswerTable a = session.get(AnswerTable.class,1);
///
/// Can you write:
///
/// a.getQuestionTable();
///
/// ❌ Impossible.
///
/// That method doesn't even exist.
///
/// Database
///
/// Hibernate usually creates three tables.
///
/// QuestionTable
///
/// question_id
///
/// question
/// AnswerTable
///
/// answer_id
///
/// answer
/// QuestionTable_AnswerTable   <-- Join Table
///
/// question_id
///
/// answer_id
///
/// Why?
///
/// Because AnswerTable has no question_id column.
///
/// Hibernate has to store the relationship somewhere, so it creates a join table.
///
/// Bidirectional Database
///
/// When you use
///
/// @ManyToOne
/// @JoinColumn(name="question_id")
///
/// Hibernate stores
///
/// AnswerTable
///
/// answer_id
///
/// answer
///
/// question_id
///
/// No join table is needed.
///
/// Comparison
/// Unidirectional	Bidirectional
/// Only one class knows the relationship	Both classes know the relationship
/// Can navigate only one way	Can navigate both ways
/// Hibernate often creates a join table (for unidirectional @OneToMany)	Usually uses a foreign key in the child table
/// Simpler	More flexible and commonly used
/// Which one is better?
///
/// For most real-world applications, bidirectional mapping is preferred because:
///
/// You can get all answers from a question.
/// You can also get the parent question from an answer.
/// It usually avoids an extra join table by storing a foreign key in the child table.
/// Easy trick to remember
///
/// Imagine a classroom.
///
/// Unidirectional
///
/// Teacher knows all students.
///
/// Teacher
///    │
///    ▼
/// Student1
/// Student2
/// Student3
///
/// Ask Student1:
///
/// "Who is your teacher?"
///
/// Student1 replies:
///
/// "I don't know."
///
/// Bidirectional
/// Teacher
///    │
///    ▼
/// Student1 ─────► Teacher
///
/// Student2 ─────► Teacher
///
/// Student3 ─────► Teacher
///
/// Now:
///
/// Teacher knows all students. ✅
/// Every student also knows their teacher. ✅
///
/// That's exactly the difference between unidirectional and bidirectional mapping in Hibernate.

/// so what does many to one and one to many tells hibernate in brief
///
/// In the shortest and most accurate form:
///
/// @OneToMany
///
/// Tells Hibernate:
///
/// "One object of this entity can be associated with multiple objects of another entity."
///
/// Example:
///
/// @OneToMany
/// private List<AnswerTable> answerlist;
///
/// Hibernate understands:
///
/// One Question
///       │
///       ├──► Answer1
///       ├──► Answer2
///       └──► Answer3
/// @ManyToOne
///
/// Tells Hibernate:
///
/// "Many objects of this entity can be associated with one object of another entity."
///
/// Example:
///
/// @ManyToOne
/// private QuestionTable questionTable;
///
/// Hibernate understands:
///
/// Answer1 ──► Question
///
/// Answer2 ──► Question
///
/// Answer3 ──► Question
///
/// Many Answers point to the same Question.
///
/// In your example
/// QuestionTable
///
/// contains
///
/// @OneToMany
/// private List<AnswerTable> answerlist;
///
/// Meaning:
///
/// One Question has many Answers.
///
/// AnswerTable
///
/// contains
///
/// @ManyToOne
/// private QuestionTable questionTable;
///
/// Meaning:
///
/// Many Answers belong to one Question.
///
/// One more thing these annotations tell Hibernate
///
/// They also tell Hibernate how to store and retrieve the relationship from the database.
///
/// @OneToMany → While fetching a Question, Hibernate knows it must retrieve multiple Answer objects.
/// @ManyToOne → While fetching an Answer, Hibernate knows it must retrieve one Question object.