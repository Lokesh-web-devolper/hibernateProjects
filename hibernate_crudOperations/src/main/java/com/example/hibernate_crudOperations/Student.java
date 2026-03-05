package com.example.hibernate_crudOperations;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "student")
public class Student {
	@Id
	private int sId;
	private String sname;
	private String branch;
	private double mobile_number;
	private int marks;
	public Student()
	{
		
	}
	public Student(int sId,String sname,String branch,double mobile_number,int marks)
	{
		this.sId = sId;
		this.sname = sname;
		this.branch = branch;
		this.mobile_number = mobile_number;
		this.marks = marks;
	}
	public int getId()
	{
		return sId;
	}
	public void setId(int sId)
	{
		this.sId = sId;
	}
	public String getSname()
	{
		return sname;
	}
	public void setSname(String sname)
	{
		this.sname = sname;
	}
	public String getBranch()
	{
		return branch;
	}
	public void setBranch(String branch)
	{
		this.branch = branch;
	}
	public double getMobile_Number()
	{
		return mobile_number;
	}
	public void setMobile_Number(double mobile_number)
	{
		this.mobile_number = mobile_number;
	}
	public int getMarks()
	{
		return marks;
	}
	public void setMarks(int marks)
	{
		this.marks = marks;
	}
	public String toString()
	{
		return "Student_ID : " + sId + 
				" \nStudent_Name : " + sname + 
				" \nStudent_Branch : " + branch + 
				" \nStudent_Mobile_Number : " + mobile_number + 
				" \nStudent_Marks: " + marks;
	}
}
