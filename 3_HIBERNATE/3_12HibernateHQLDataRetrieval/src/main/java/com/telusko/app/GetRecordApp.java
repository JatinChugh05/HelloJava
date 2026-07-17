package com.telusko.app;


import com.telusko.model.Student;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.List;

public class GetRecordApp {

    public static void main(String[] args) {

        SessionFactory sessionFactory =  new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
        Session session1 = null;






        try {
            session1 = sessionFactory.openSession();

            /// Creating HQL Query
            /// Case 1 -> Retrieving all the records
//            Query <Student> query = session1.createQuery("FROM Student",Student.class); /// it will give the query object which consist of student object records
//            List<Student> studentList = query.list(); /// Whatever data the query got in the form of result set, we convert it into the list

            /// Case 2 -> Retrieving based on the specific condition
//            Query <Student> query = session1.createQuery("FROM Student WHERE scity =:city ",Student.class);
//            /// now we have to set the parameter of which city as well
//            query.setParameter("city","Bengaluru");
//            List<Student> studentList = query.list();

//            /// Case 3 -> selecting only specific column or field on the basis of specific conddition
//            Query <String> query = session1.createQuery("SELECT sname FROM Student WHERE scity =:city ",String.class); /// because this type we are only retrieving the names and not the Whole student object
//            /// now we have to set the parameter of which city as well
//            query.setParameter("city","Bengaluru");
//            List<String> studentList = query.list();

            /// we can also do it like that
            /// Case 3 -> selecting only specific column or field on the basis of specific conddition
            Query <String> query = session1.createQuery("SELECT sname FROM Student WHERE scity IN(:city1,:city2)",String.class); /// because this type we are only retrieving the names and not the Whole student object
            /// now we have to set the parameter of which city as well
            query.setParameter("city1","Bengaluru");
            query.setParameter("city2","Mumbai");
            List<String> studentList = query.list();

            /// now we have our data that is record of all student objects in a studentList

            for (String s : studentList){
                System.out.println(s);
            }
        }
        catch (HibernateException e){
            e.printStackTrace();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        finally {
            session1.close();
            sessionFactory.close();

        }
    }
}

/// At this point:
///
/// Query<Student> query = session1.createQuery(...);
///
/// No data has been fetched yet.
///
/// The Query<Student> object does not contain the student records. It only contains the HQL query and knows how to execute it.
///
/// Think of it like this:
///
/// createQuery()
///         │
///         ▼
/// Creates a Query object
///         │
///         ▼
/// (No database access yet)
///
/// Only when you execute:
///
/// query.list();
///
/// does Hibernate:
///
/// Send the HQL to Hibernate.
/// Hibernate converts it into SQL.
/// SQL is executed on the database.
/// The database returns the result set.
/// Hibernate converts each row into a Student object.
/// Those Student objects are placed into a List<Student>.