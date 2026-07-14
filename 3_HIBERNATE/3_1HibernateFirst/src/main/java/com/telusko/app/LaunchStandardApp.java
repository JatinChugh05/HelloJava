package com.telusko.app;

import com.telusko.model.Student;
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

        /// Step 1 -> Create the Configuration Object ///
        config = new Configuration();

        /// Step 2 -> Configure the hibernate.cfg.xml file into the configuration Object ///
        config.configure();

        /// Step 3 -> Create SessionFactory Object ///
        sessionFactory = config.buildSessionFactory();

        /// Step 4 -> Get the Session Object from SessionFactory ///
        session = sessionFactory.openSession();

        ///Create Object which is going to be inserted
        Student student = new Student();
        student.setSid(3);
        student.setSname("Ram");
        student.setScity("Bengaluru");

        try {
            /// Step 5 -> For non-SELECT methods we have to begin the Transaction within session ///
            transaction = session.beginTransaction();

            /// Step 6 -> now i, want to insert the entire object ///
            session.persist( student);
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
