package com.telusko.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/// we want this class name to be the table name in the DB so we can se the annotation here as entity
@Entity
@Table(name = "StudentTable")
public class Student {

    @Id
    private Integer sid; /// now this column will become the primary key

    private String sname;

    private String scity;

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

    public Student() {
        System.out.println("Zero Param Constructor For Hibernate");
    }
}
