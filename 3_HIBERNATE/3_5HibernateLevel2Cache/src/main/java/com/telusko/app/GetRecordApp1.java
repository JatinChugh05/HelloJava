package com.telusko.app;

import com.telusko.model.Student;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class GetRecordApp1 {

    public static void main(String[] args) {

        SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
        Session session1 = null;
        Session session2 = null;


        try {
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
            Student student3 = session2.get(Student.class,1);
            System.out.println(student3);

            Student student4 = session2.get(Student.class,1 );
            System.out.println(student4);

            /// Conclusion - Here we don't have separate cache for all Session objects , but we have the common cache
            /// for all the session objects, it's there at the session factory level from where all the sessions objects
            /// are produced , therefore in the above example through session1 query executes and later if we try to fetch
            /// that student with same id and different session object then we get it from L2 caching memory






        }
        catch (HibernateException e) {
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
