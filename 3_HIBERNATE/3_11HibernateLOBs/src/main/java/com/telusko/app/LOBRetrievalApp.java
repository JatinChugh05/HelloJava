package com.telusko.app;

import com.telusko.model.StudentInfo1;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.io.*;

public class LOBRetrievalApp {

    public static void main(String[] args) {

        Configuration config = null;
        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;
        Boolean flag = false;
        FileOutputStream fos = null;
        FileWriter  writer = null;

        config = new Configuration();

        config.configure();

        config.addAnnotatedClass(StudentInfo1.class);

        sessionFactory = config.buildSessionFactory();

        session = sessionFactory.openSession();
        StudentInfo1 studentInfo1 = session.get(StudentInfo1.class,1);

        try {
            /// here we have to specify the path that where we want our file in the system
            fos = new FileOutputStream("/home/jatin/Documents/newImage.jpg"); /// If newImage.jpg doesn't exist,Java automatically creates it
            writer = new FileWriter("/home/jatin/Documents/output.txt"); /// Now anything you write through fos will be stored in output.txt.
            fos.write(studentInfo1.getImage());
            writer.write(studentInfo1.getTextFile());
        }
        catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        catch (Exception e1){
            e1.printStackTrace();
        }

        finally {
            /// Step 8 -> Close the Session ///

            try {
                fos.close();
                writer.close();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            session.close();
            sessionFactory.close();
        }
    }
}
