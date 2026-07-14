package com.telusko.app;

import com.telusko.model.Employee1;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LaunchSelective {

    public static void main(String[] args) {

       SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Employee1.class).buildSessionFactory();
        Session session = null;
        Transaction transaction = null;
        boolean flag = false;

        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();

            Employee1 e = new Employee1();

            e.setEid(1);
            e.setEage(17);
            e.setEname("Rohan");
            e.setEcity("BLR");

            session.persist(e);
            flag = true;
        }
        catch (HibernateException e) {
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
