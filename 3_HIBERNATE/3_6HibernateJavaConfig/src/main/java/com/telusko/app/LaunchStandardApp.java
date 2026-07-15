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

        config = new Configuration();

        /// now see here we are not going to use the config file instead we add the configurations through Java code
        /// By the way that's not a good approach for the application development , we should use separate file
//        config.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
//        config.setProperty("hibernate.connection.url", "jdbc:mysql://localhost:3306/telusko_db");
//        config.setProperty("hibernate.connection.password", "Jatin@6116");
//        config.setProperty("hibernate.connection.username", "jatin");
//        config.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
//        config.setProperty("hibernate.hbm2ddl.auto", "update");
//        config.setProperty("hibernate.show_sql", "true");
//        config.setProperty("hibernate.format_sql", "true");

        /// similarly we can also give configuration details in Application.properties file
        /// and we don't have to configure that file specially it will be automatically configured during config object creation
        /// but still with this file we can only provide the configuration details and has to do mapping by ourselves

        config.addAnnotatedClass(Student.class);

        sessionFactory = config.buildSessionFactory();

        session = sessionFactory.openSession();

        ///Create Object which is going to be inserted
        Student student = new Student();
        student.setSid(4);
        student.setSname("Ramesh");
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
