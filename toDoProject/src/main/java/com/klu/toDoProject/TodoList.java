package com.klu.toDoProject;
import javax.persistence.*;
@Entity
@Table(name="todolist")
public class TodoList {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String task;
	public TodoList()
	{
		
	}
	public TodoList(String task)
	{
		this.task = task;
	}
	public int getId()
	{
		return id;
	}
	public void setTask(String task)
	{
		this.task = task;
	}
	public String getTask()
	{
		return task;
	}
	public String toString()
	{
		return "ID = " + id + " TASK = " + task;
	}
}
