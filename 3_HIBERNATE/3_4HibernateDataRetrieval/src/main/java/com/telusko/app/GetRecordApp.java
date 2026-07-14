package com.telusko.app;

import com.telusko.model.Student;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class GetRecordApp {

    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
        Session session = null;
        Session session1 = null;
        Session session2 = null;


        try {
            session = sessionFactory.openSession();
            /// Internally Hibernate here receives a Resultset from jdbc environment , but we give the default constructor in the
            /// student class it makes use of that and on the basis of the configuration file it calls the constructor and makes a
            /// student object and by using the setters it injects the values it receives into that object
//            Student student =  session.get(Student.class,1);
//            System.out.println(student);

            /// so the above written get() method is old and this one is also old
//            Student student = session.load(Student.class,1);

            //// this one is the new method
//            Student student = session.getReference(Student.class,1);
//
//            if(student !=null) {
//                System.out.println("Id is:" + student.getSid());
//                System.out.println("Name is:" + student.getSname());
//                System.out.println("City is:" + student.getScity());
//            }
//            else System.out.println("There is no data/Record with given id");

            /// Now we will learn about the L1 Caching

            session1 = sessionFactory.openSession();
            session2 = sessionFactory.openSession();

            /// Every session object got their own L1 Caching area
            Student student1 = session1.get(Student.class,1);
            System.out.println(student1);

            /// now again if we try to get the same object of id=1 with same session1 object then the hibernate
            /// will not again write a query and create a object so it just returns the object present in the L1 Cache
            Student student2 = session1.get(Student.class,1);
            System.out.println(student2);

            /// so this is all about the session1 object,but now we will retrieve using session2 object and this session
            /// objecct will have now new L1 cache area separate from the session1 objecgt
            Student student3 = session2.get(Student.class,2);
            System.out.println(student3);

            Student student4 = session2.get(Student.class,2);
            System.out.println(student4);

            /// Conclusion - every different session object we have  seperate L1 Caching here if we try to retrieve the
            /// same data again and again then the call will not go to the DB,instead it just checks the cache first and
            /// return it from there if the object is present there





        }
        catch (HibernateException e) {
            e.printStackTrace();
        }
        catch (Exception e){
            e.printStackTrace();
        }

        finally {

            session.close();
            sessionFactory.close();
        }
    }
}

/// /// ========================= Lazy Loading vs Eager Loading ========================= ///
///
/// /*
/// Lazy Loading
/// ------------
/// -> The actual object is NOT loaded immediately from the database.
/// -> Hibernate first creates a PROXY OBJECT.
/// -> Data is fetched only when we access any property of the object.
/// -> Saves memory and improves performance if the object is not used.
/// -> By default, Hibernate's load() and JPA's getReference() use Lazy Loading.
///
/// Flow:
///
/// load()/getReference()
///         │
///         ▼
/// Creates Proxy Object
///         │
///         ▼
/// Property Accessed ?
///      │          │
///     No          Yes
///      │           │
///      ▼           ▼
/// No SQL      SQL Executed
///              Actual Object Loaded
/// */
///
///
/// /*
/// Eager Loading
/// -------------
/// -> The actual object is loaded immediately from the database.
/// -> No proxy object is created.
/// -> SQL is executed immediately.
/// -> Suitable when object data is required instantly.
/// -> Hibernate's get() follows Eager Loading.
///
/// Flow:
///
/// get()
///   │
///   ▼
/// SQL Executed Immediately
///   │
///   ▼
/// Actual Object Created
///   │
///   ▼
/// Data Ready To Use
/// */
///
///
///
///
/// /// ========================= Actual Object vs Proxy Object ========================= ///
///
/// /*
/// Actual Object
/// -------------
/// -> Contains complete data.
/// -> Created after executing SQL query.
/// -> Returned by get().
///
/// Proxy Object
/// ------------
/// -> Dummy object created by Hibernate.
/// -> Initially contains only the primary key.
/// -> Remaining data is fetched only when required.
/// -> Returned by load() and getReference().
/// */
///
///
///
///
/// /// ========================= get() vs load() vs getReference() ========================= ///
///
/// /*
/// get()
/// -----
/// -> Hibernate Method.
/// -> Uses Eager Loading.
/// -> Immediately executes SQL.
/// -> Returns Actual Object.
/// -> If record is not found -> returns NULL.
/// -> No proxy object is created.
///
///
/// load()
/// ------
/// -> Hibernate Method.
/// -> Uses Lazy Loading.
/// -> Initially returns Proxy Object.
/// -> SQL executes only when object's data is accessed.
/// -> If record is not found -> ObjectNotFoundException is thrown
///    (when the proxy is initialized by accessing its data).
///
///
/// getReference()
/// --------------
/// -> JPA Method.
/// -> Similar to Hibernate's load().
/// -> Uses Lazy Loading.
/// -> Initially returns Proxy Object.
/// -> SQL executes only when object's data is accessed.
/// -> If record is not found -> EntityNotFoundException is thrown
///    (when the proxy is initialized by accessing its data).
