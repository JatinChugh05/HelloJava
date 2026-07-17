package telusko.com.app;


import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import telusko.com.model.Student;

public class LaunchDelete {

    public static void main(String[] args) {

        SessionFactory sessionFactory =  new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
        Session session = null;
        Transaction transaction = null;
        Boolean flag = false;
        int rowAffected = 0;




        try {
            session  = sessionFactory.openSession();
            transaction = session.beginTransaction();

            /// for non-select tasks it requires the Transaction Object
            /// Deleting Records
            rowAffected = session.createMutationQuery("DELETE FROM  Student WHERE sid =:id ").setParameter("id",2).executeUpdate();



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
                System.out.println("No. of rows deleted :"+rowAffected);
            }
            else {
                transaction.rollback();
                System.out.println("No. of rows deleted :"+rowAffected);
            }
            session.close();
            sessionFactory.close();

        }
    }
}
