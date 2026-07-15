package telusko.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import telusko.model.Answer;
import telusko.model.Question;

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

        Question q1 = new Question();
        q1.setId(1);
        q1.setQuestion("What is Hibernate");

        Answer answer1 = new Answer();
        answer1.setId(1);
        answer1.setAnswer("Hibernate is an OMR Framework");

        q1.setAnswer(answer1);

        /// creating one more object

        Question q2 = new Question();
        q2.setId(2);
        q2.setQuestion("What is JPA?");

        Answer answer2 = new Answer();
        answer2.setId(2);
        answer2.setAnswer("specification used to persist data bw Java object and relational DB");

        q2.setAnswer(answer2);

        /// First go to the step 5 then read about the retrieval during revision
        /// see now after establishing a relation bw two entities
        /// now if try to retrieve data from table suppose we try to get the question , we also get the associated
        /// answer along with it because of the left join concept behind the scence, hibernate joins the both entities

        Question qa = session.get(Question.class,1);
        System.out.println(qa);

        try {
            /// Step 5 -> For non-SELECT methods we have to begin the Transaction within session ///
//            transaction = session.beginTransaction();

//            /// Step 6 -> now i, want to insert the entire object ///
//            session.persist(q1);
//            session.persist(q2);
//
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

/// ========================= Hibernate One-to-One Mapping ========================= ///
///
/// /*
/// One-to-One Mapping
/// ------------------
/// -> One object of Entity A is associated with only one object of Entity B.
/// -> Similarly, one object of Entity B is associated with only one object of Entity A.
///
/// Example:
/// --------
/// Person  <------->  Passport
///
/// One Person has one Passport.
/// One Passport belongs to one Person.
///
/// In the database:
///
/// Person Table                  Passport Table
/// ------------                 ----------------
/// person_id (PK)               passport_id (PK)
/// name                         passport_no
/// passport_id (FK)  ---------> passport_id
///
///
/// Hibernate uses:
/// ---------------
/// @OneToOne
///
/// To specify the relationship between the two entities.
///
/// If one table contains the foreign key, we can specify it using:
///
/// @JoinColumn(name = "passport_id")
///
///
/// Flow:
/// -----
///
/// Person Object
///       │
///       ▼
/// Passport Object
///       │
/// Hibernate maps the relationship
///       │
///       ▼
/// Person Table <------ Foreign Key ------> Passport Table
///
///
/// Real-life Examples:
/// -------------------
/// 1. Person ↔ Passport
/// 2. Student ↔ ID Card
/// 3. Employee ↔ Parking Space
/// 4. User ↔ Profile



/// /// ========================= Java Object References & Hibernate One-to-One ========================= ///
///
/// /*
/// 1. What actually happens in:
///
/// q1.setAnswer(answer1);
///
/// Many beginners think that only the answer text is passed.
///
/// This is WRONG.
///
/// Actually, the entire Answer object reference is passed.
///
/// Suppose:
///
/// Answer answer1 = new Answer();
/// answer1.setId(1);
/// answer1.setAnswer("Hibernate is an ORM Framework");
///
/// Question q1 = new Question();
///
/// q1.setAnswer(answer1);
///
/// Internally, the setter works like:
///
/// public void setAnswer(Answer answer){
///     this.answer = answer;
/// }
///
/// Here,
///
/// this.answer = answer1;
///
/// means the reference of answer1 is copied into the answer field
/// present inside Question.
///
/// No new Answer object is created.
/// No data is copied.
///
/// Both references point to the SAME Answer object.
///
///
/// Memory Representation:
///
/// Question q1
/// ----------------------------
/// id = 1
/// question = "What is Hibernate"
///
/// answer ----------------------------+
///                                    |
///                                    |
///                                    ▼
///                           Answer Object
///                           ----------------------
///                           id = 1
///                           answer = "Hibernate is an ORM Framework"
///
/// Both 'answer1' and 'q1.answer' refer to the same object.
///
/// */
///
///
///
///
/// /// ========================= Role of @OneToOne ========================= ///
///
/// /*
/// @OneToOne does NOT create any object.
///
/// @OneToOne only tells Hibernate:
///
/// "Whenever this Answer object is associated with a Question object,
/// store this relationship as One-To-One in the database."
///
/// Java creates the relationship using:
///
/// q1.setAnswer(answer1);
///
/// Hibernate stores that relationship in the database because of:
///
/// @OneToOne
///
/// Hence,
///
/// setAnswer() -> Creates relationship in Java memory.
///
/// @OneToOne -> Tells Hibernate how to persist that relationship in the database.
///
/// */
///
///
///
///
/// /// ========================= What happens during persist() ========================= ///
///
/// /*
/// Question q1
///
/// id = 1
/// question = "What is Hibernate"
///
/// answer ---> Answer(id = 1)
///
/// When we execute:
///
/// session.persist(q1);
///
/// Hibernate observes:
///
/// Question is linked to Answer.
///
/// Therefore it stores something similar to:
///
/// Question Table
///
/// id | question               | answer_id
/// -----------------------------------------
/// 1  | What is Hibernate      |     1
///
///
/// Answer Table
///
/// id | answer
/// ------------------------------
/// 1  | Hibernate is an ORM Framework
///
///
/// Notice:
///
/// answer_id = 1
///
/// This Foreign Key stores the relationship between Question and Answer.
///
/// */
///
///
///
///
/// /// ========================= What happens while fetching Question ========================= ///
///
/// /*
/// Suppose we execute:
///
/// Question q = session.get(Question.class,1);
///
/// Hibernate first fetches:
///
/// Question Table
///
/// id = 1
/// question = "What is Hibernate"
/// answer_id = 1
///
/// Now Hibernate sees:
///
/// answer_id = 1
///
/// It understands that this Question is related to
/// Answer whose primary key is 1.
///
/// So Hibernate fetches Answer(id = 1)
/// from Answer table.
///
/// Then internally Hibernate performs something similar to:
///
/// Answer ans = new Answer();
/// ...
/// q.setAnswer(ans);
///
/// We NEVER write this code.
///
/// Hibernate does it automatically.
///
/// Therefore when we write:
///
/// q.getAnswer().getAnswer();
///
/// we automatically get:
///
/// "Hibernate is an ORM Framework"
///
/// */
///
///
///
///
/// /// ========================= Easy Flow ========================= ///
///
/// /*
///
/// Java Objects
///
/// Question ---------------> Answer
///      |
///      | setAnswer(answer1)
///      |
///      ▼
///
/// Hibernate
///
/// @OneToOne
///
///      │
///      ▼
///
/// Database
///
/// Question Table ---- Foreign Key ----> Answer Table
///
///      │
///      ▼
///
/// session.get(Question.class,id)
///
///      │
///      ▼
///
/// Hibernate reads the Foreign Key
///
///      │
///      ▼
///
/// Fetches corresponding Answer
///
///      │
///      ▼
///
/// Internally links both objects again
///
///      │
///      ▼
///
/// Question Object returned with Answer Object attached.
///
/// */
///
///
///
///
/// /// ========================= Important Points ========================= ///
///
/// /*
///
/// 1. setAnswer(answer1)
///    -> Passes the reference of Answer object.
///
/// 2. No data is copied.
///    -> Only object reference is copied.
///
/// 3. @OneToOne
///    -> Does NOT create objects.
///    -> Only defines mapping between entities.
///    -> After adding @OneToOne
///    -> Hibernate creates a Foreign Key.
///
/// 4. session.persist()
///    -> Stores both data and their relationship.
///
/// 5. session.get()
///    -> Hibernate recreates the relationship by reading
///       the Foreign Key from the database.
///
/// 6. The Answer object is NOT remembered from RAM.
///    -> Hibernate creates a NEW Answer object while fetching
///       and internally associates it with the fetched Question


/// /// ========================= Role of Foreign Key ========================= ///
///
/// /*
///
/// Foreign Key is the backbone of every association.
///
/// A Foreign Key stores the Primary Key of another table
/// and creates a link between the two tables.
///
/// Example:
///
/// Question Table
///
/// id | question               | answer_id
/// -----------------------------------------
/// 1  | What is Hibernate      |     1
///
///
/// Answer Table
///
/// id | answer
/// ------------------------------
/// 1  | Hibernate is an ORM Framework
///
///
/// Here,
///
/// answer_id is the Foreign Key.
///
/// Its value (1) is actually the Primary Key of the Answer table.
///
/// This tells Hibernate:
///
/// "This Question is associated with Answer whose id = 1."
///
///
/// During Retrieval:
///
/// Question q = session.get(Question.class,1);
///
/// Step 1:
/// Hibernate fetches the Question row.
///
/// Question Table
///
/// id = 1
/// question = "What is Hibernate"
/// answer_id = 1
///
/// Step 2:
/// Hibernate reads the Foreign Key.
///
/// answer_id = 1
///
/// Step 3:
/// Hibernate searches the Answer table for:
///
/// Answer.id = 1
///
/// Step 4:
/// It creates the corresponding Answer object.
///
/// Step 5:
/// Hibernate internally performs:
///
/// q.setAnswer(answerObject);
///
/// Therefore, when we write:
///
/// q.getAnswer().getAnswer();
///
/// we automatically get:
///
/// "Hibernate is an ORM Framework"
///
///
/// Important:
///
/// The Foreign Key does NOT store the complete Answer object.
///
/// It stores ONLY the Primary Key (id) of the related Answer.
///
/// Hibernate uses this Primary Key to fetch the complete Answer object
/// and recreate the relationship in Java memory.
///
/// Without the Foreign Key, Hibernate would never know
/// which Answer belongs to which Question.
///
/// */