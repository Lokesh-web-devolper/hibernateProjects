package com.example;
import javax.persistence.*;
@Entity
public class Student {
	@Id
	private int sId;
	private String sname;
	private String branch;
	private int smarks;
	public void setSid(int sId)
	{
		this.sId = sId;
	}
	public int getSid()
	{
		return sId;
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
	public int getSmarks()
	{
		return smarks;
	}
	public void setSmarks(int smarks)
	{
		this.smarks = smarks;
	}
	public String toString()
	{
		return "Student_ID : " + sId +
				" Student_Name : " + sname + 
				" Student_Branch : " + branch + 
				" Student_Marks : " + smarks;
	}
}
