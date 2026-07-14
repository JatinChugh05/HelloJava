package com.telusko.app;

import com.telusko.model.Student;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LaunchUpdate {

    public static void main(String[] args) {

        /// Here we didn't mention which class to be mapped in the configuration file so we have to mention it here

//        Configuration config = new Configuration();
//        config.configure();
//
//        config.addAnnotatedClass(Student.class);
//
//        SessionFactory sessionFactory = config.buildSessionFactory();

        /// instead of writing this all we can also do it like that by chaining


        SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
        Session session = null;
        Transaction transaction = null;
        Boolean flag = false;

        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();

            /// creating object of student which we want to update
            Student st = new Student();
            st.setSid(3);
            st.setSname("Harsh");
            st.setScity("Jaipur"); /// earlier we insert Bengaluru here in the DB and now we are updating

//            session.update(st); this is the depricated method which we use earlier and now this one is the latest
            session.merge(st);
            flag = true;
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
