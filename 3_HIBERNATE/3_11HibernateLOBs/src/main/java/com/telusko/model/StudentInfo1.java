package com.telusko.model;

import jakarta.persistence.*;

import java.util.Arrays;

@Entity
@Table(name = "StudentInfo1") /// so here we specified the name of the table of our own choice
public class StudentInfo1 {

    @Id
    /// Now if we want id to be generated automatically during inserting then we can use that annotation
    @GeneratedValue(strategy = GenerationType.IDENTITY) /// though this hibernate generates its own sequence starting from 1,2,3...
    private Integer sid; /// now this column will become the primary key

    private String scity;

    private String sname;

    /// to store a Blob we have to take array of datatype byte
    @Lob
    /// if the image size is larger,then it can give exception at run time to avoid that,we can use that annotation
    @Column(length = 10000)
    private byte [] image;

    /// Similarly to store a Clob we have to take array of datatype char
    @Lob
    private char [] textFile;

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public char[] getTextFile() {
        return textFile;
    }

    public void setTextFile(char[] textFile) {
        this.textFile = textFile;
    }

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
        return "StudentInfo1{" +
                "sid=" + sid +
                ", scity='" + scity + '\'' +
                ", sname='" + sname + '\'' +
                ", image=" + Arrays.toString(image) +
                ", textFile=" + Arrays.toString(textFile) +
                '}';
    }

    /// see we also have to create one zero param constructor of the class because the hibernate will use it internally

    public StudentInfo1() {
        System.out.println("Zero Param Constructor For Hibernate");
    }
}
