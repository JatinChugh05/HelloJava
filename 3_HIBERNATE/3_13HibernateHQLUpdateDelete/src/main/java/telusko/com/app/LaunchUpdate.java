package telusko.com.app;


import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import telusko.com.model.Student;

import javax.management.Query;

public class LaunchUpdate {

    public static void main(String[] args) {

        SessionFactory sessionFactory =  new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
        Session session = null;
        Transaction transaction = null;
        boolean flag = false;
        int rowAffected = 0;




        try {
            session  = sessionFactory.openSession();
            transaction = session.beginTransaction();


//           rowAffected = session.createQuery("UPDATE Student SET scity =:city").setParameter("city","Chennai").executeUpdate();
            /// the above method of update is deprecated instead we can use that
           MutationQuery query =  session.createMutationQuery("UPDATE Student SET scity =:newcity WHERE scity =:oldcity");
           query.setParameter("newcity", "Delhi");
           query.setParameter("oldcity", "Bengaluru");
           rowAffected = query.executeUpdate();




            /// for non-select tasks it requires the Transaction Object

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
                transaction.commit();
                System.out.println("No. of rows updated :"+rowAffected);
            }
            else {
                transaction.rollback();
                System.out.println("No. of rows updated :"+rowAffected);
            }
            session.close();
            sessionFactory.close();

        }
    }
}
