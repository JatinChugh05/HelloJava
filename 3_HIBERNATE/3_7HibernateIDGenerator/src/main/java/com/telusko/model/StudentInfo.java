package com.telusko.model;

import jakarta.persistence.*;
import jakarta.persistence.SequenceGenerator;

@Entity
@Table(name = "StudentInfo") /// so here we specified the name of the table of our own choice
public class StudentInfo {

    @Id
    /// Now if we want id to be generated automatically during inserting then we can use that annotation
    @GeneratedValue(generator = "my_seq", strategy = GenerationType.IDENTITY) /// though this hibernate generates its own sequence starting from 1,2,3...
    @SequenceGenerator(name = "my_seq",sequenceName = "My_OwnSequence",initialValue = 100,allocationSize = 1) /// here name param is for mapping with generated value,and the actual value which
    /// DB will use to get the sequence /// now it will start from 100 /// and allocation size = 1 means increment by 1 only
    private Integer sid; /// now this column will become the primary key

    private String scity;

    private String sname;


    /// Generating the setters and getters
    public Integer getSid() {
        return sid;
    }

    public void setSid(Integer sid) {
        this.sid = sid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getScity() {
        return scity;
    }

    public void setScity(String scity) {
        this.scity = scity;
    }

    @Override
    public String toString() {
        return "Student{" +
                "sid=" + sid +
                ", sname='" + sname + '\'' +
                ", scity='" + scity + '\'' +
                '}';
    }

    /// see we also have to create one zero param constructor of the class because the hibernate will use it internally

    public StudentInfo() {
        System.out.println("Zero Param Constructor For Hibernate");
    }
}
