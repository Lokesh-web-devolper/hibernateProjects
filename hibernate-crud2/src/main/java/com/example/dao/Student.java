package com.example.dao;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "student")
public class Student {

    @Id
    private int sid;

    private String sname;
    private String branch;
    private int smarks;
    public int getSid() {
        return sid;
    }
    public void setSid(int sid) {
        this.sid = sid;
    }
    public String getSname() {
        return sname;
    }
    public void setSname(String sname) {
        this.sname = sname;
    }
    public String getBranch() {
        return branch;
    }
    public void setBranch(String branch) {
        this.branch = branch;
    }
    public int getSmarks() {
        return smarks;
    }
    public void setSmarks(int smarks) {
        this.smarks = smarks;
    }
    public String toString() {
        return "Student [sid=" + sid +
               ", sname=" + sname +
               ", branch=" + branch +
               ", smarks=" + smarks + "]";
    }
}
