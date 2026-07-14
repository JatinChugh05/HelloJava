package com.telusko.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

@Entity
public class Employee1 {

    @Id
    private Integer eid;
    private String ename;

    /// now suppose we don't want the ecity to be the column in table then
    /// even if we add the value of the city in the launch file still it will not come in the table
    @Transient
    private String ecity;
    private Integer eage;

    public Employee1() {
        System.out.println("Zero Param Constructor For Hibernate");
    }

    public Integer getEid() {
        return eid;
    }

    public void setEid(Integer eid) {
        this.eid = eid;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public String getEcity() {
        return ecity;
    }

    public void setEcity(String ecity) {
        this.ecity = ecity;
    }

    public Integer getEage() {
        return eage;
    }

    public void setEage(Integer eage) {
        this.eage = eage;
    }

    @Override
    public String toString() {
        return "Employee1{" +
                "eid=" + eid +
                ", ename='" + ename + '\'' +
                ", ecity='" + ecity + '\'' +
                ", eage=" + eage +
                '}';
    }
}
