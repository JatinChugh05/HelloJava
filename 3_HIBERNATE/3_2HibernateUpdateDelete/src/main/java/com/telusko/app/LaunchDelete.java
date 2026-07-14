package com.telusko.app;

import com.telusko.model.Student;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LaunchDelete {

    public static void main(String[] args) {


        SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
        Session session = null;
        Transaction transaction = null;
        Boolean flag = false;

        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();

            /// deleting object of student which we first updates in the LaunchUpdate
            Student st = new Student();
            st.setSid(3);
            st.setSname("Harsh");
            st.setScity("Jaipur"); /// earlier we insert Bengaluru here in the DB and now we are updating

            /// adding this as an example so we can delete it
//            session.persist(st);
            /// session.delete() this is the deprecated method which we use earlier and now this one is the latest
//            session.delete(st);
            session.remove(st);
            flag = true;
        }

        catch (HibernateException e) {
            throw new RuntimeException(e);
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
