/// in the class -> model/student we have written that class which we wanted to be mapped with DB
/// and in this class we write the logic to activate hibernate

package com.telusko.app;

import com.telusko.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LaunchFirstApp {

    public static void main(String[] args) {

        /// Step 1 -> Create the Configuration Object ///
        Configuration config = new Configuration();

        /// Step 2 -> Configure the hibernate.cfg.xml file into the configuration Object ///
        config.configure("hibernate.cfg.xml"); /// configuration files contains mapping details and DB username,pass etc

        /// Step 3 -> Create SessionFactory Object ///
        SessionFactory sessionFactory = config.buildSessionFactory();

        /// Step 4 -> Get the Session Object from SessionFactory ///
        Session session =  sessionFactory.openSession(); /// using that session object we can perform the operations

        /// Step 5 -> For non-SELECT methods we have to begin the Transaction within session ///
        Transaction transaction  = session.beginTransaction();

        ///now we can perform the operations

        Student student = new Student();
        student.setSid(1);
        student.setSname("Rohan");
        student.setScity("Bengaluru");

        /// Step 6 -> now i, want to insert the entire object ///
        session.save(student);

        /// Step 7 -> Performing Transaction Operations ///
        transaction.commit();

        /// Step 8 -> Close the Session ///
        session.close();

    }
}

/// A SessionFactory is responsible for creating Session objects.
/// Think of it like this:
///
/// SessionFactory = A factory 🏭
/// Session = A worker 👷
///
/// The factory doesn't do the work itself. It simply creates workers whenever you need one.
///
/// Configuration
///       │
///       ▼
/// SessionFactory
///       │
/// Creates
///       ▼
/// Session
///       │
/// Performs CRUD operations
///       ▼
/// Database


/// So the responsibilities are different:
///
/// Session → Performs database operations (insert, update, delete, fetch).
/// Transaction → Controls whether those operations are permanently saved (commit) or canceled (rollback).
/// "Here we are storing the reference to the Transaction object so that later we can call commit() or rollback() on the
/// transaction. The actual insert operation is performed by the Session object."