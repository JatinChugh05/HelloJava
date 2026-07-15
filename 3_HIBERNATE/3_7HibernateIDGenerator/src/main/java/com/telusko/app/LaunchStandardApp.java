package com.telusko.app;

import com.telusko.model.StudentInfo;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LaunchStandardApp {

    public static void main(String[] args) {

        Configuration config = null;
        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;
        Boolean flag = false;

        config = new Configuration();

        config.configure();

        config.addAnnotatedClass(StudentInfo.class);

        sessionFactory = config.buildSessionFactory();

        session = sessionFactory.openSession();

        ///Create Object which is going to be inserted
        StudentInfo student = new StudentInfo();
//        student.setSid(2); /// now there is no need to add this
        student.setSname("Rohan");
        student.setScity("London");

        try {
            /// Step 5 -> For non-SELECT methods we have to begin the Transaction within session ///
            transaction = session.beginTransaction();

            /// Step 6 -> now i, want to insert the entire object ///
            session.persist(student);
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
