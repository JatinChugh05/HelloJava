package com.telusko.app;

import com.telusko.model.Courses;
import com.telusko.model.Students;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LaunchStandardApp {

    public static void main(String[] args) {

        Configuration config = null;
        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;
        Boolean flag = false;

        config = new Configuration();

        config.configure();

        sessionFactory = config.buildSessionFactory();

        session = sessionFactory.openSession();

        /// creating the objects to be inserted

        Courses c1 = new Courses();
        c1.setId(1);
        c1.setCourseName("Java");
        c1.setCoursePrice(1999);


        Courses c2 = new Courses();
        c2.setId(2);
        c2.setCourseName("Hibernate");
        c2.setCoursePrice(499);

        Courses c3 = new Courses();
        c3.setId(3);
        c3.setCourseName("SpringBoot");
        c3.setCoursePrice(999);

        Set<Courses> set1 = new HashSet<>();
        set1.add(c1);
        set1.add(c2);
        set1.add(c3);

        /// here we have to create one more collection because in case of many to many its also possible any student has
        /// chosen the two subjects only

        Set<Courses> set2 = new HashSet<>();
        set2.add(c1);
        set2.add(c2);

        /// similarly creating objects for students as well

        Students s1 = new Students();
        s1.setId(1);
        s1.setName("Ramesh");
        s1.setCity("Chennai");
        /// here we establish the many-to-many connection by assigning many courses to student s1
        s1.setCourses(set1);

        Students s2 = new Students();
        s2.setId(2);
        s2.setName("Harsh");
        s2.setCity("Jaipur");
        /// similarly here we establish the many-to-many connection by assigning many courses to student s2, see the student
        /// s1 also have the courses c1 ,c2 along with c3 ,so  here satisfies the thing many-to-many relation
        s2.setCourses(set2);

        Students s3 = new Students();
        s3.setId(3);
        s3.setName("Shushil");
        s3.setCity("Mumbai");
        /// Similarly here we establish the many-to-many connection by assigning many courses to student s1
        s3.setCourses(set2);

        /// retrieving data after the Step 5
        Students student1 = session.get(Students.class,1);
        System.out.println(student1);
        System.out.println("*****************");

        Students student2 = session.get(Students.class,2);
        System.out.println(student2);
        System.out.println("*****************");

        Students student3 = session.get(Students.class,3);
        System.out.println(student3);


         try {
            /// Step 5 -> For non-SELECT methods we have to begin the Transaction within session ///
//            transaction = session.beginTransaction();
//
//            /// Step 6 -> now i, want to insert the entire object ///
//            session.persist(s1);
//            session.persist(s2);
//            session.persist(s3);
//            flag = true;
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

