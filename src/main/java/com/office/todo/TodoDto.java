package com.office.todo;

public class TodoDto {

	private int todoNo;
	private String todoTitle;
	private String todoContent;
	private String todoRegDate;
	private String todoModDate;
	private int todoDone;
	
	public TodoDto() {
		// TODO Auto-generated constructor stub
	}

	public TodoDto(int todoNo, String todoTitle, String todoContent, String todoRegDate, String todoModDate,
			int todoDone) {
		super();
		this.todoNo = todoNo;
		this.todoTitle = todoTitle;
		this.todoContent = todoContent;
		this.todoRegDate = todoRegDate;
		this.todoModDate = todoModDate;
		this.todoDone = todoDone;
	}

	public int getTodoNo() {
		return todoNo;
	}

	public void setTodoNo(int todoNo) {
		this.todoNo = todoNo;
	}

	public String getTodoTitle() {
		return todoTitle;
	}

	public void setTodoTitle(String todoTitle) {
		this.todoTitle = todoTitle;
	}

	public String getTodoContent() {
		return todoContent;
	}

	public void setTodoContent(String todoContent) {
		this.todoContent = todoContent;
	}

	public String getTodoRegDate() {
		return todoRegDate;
	}

	public void setTodoRegDate(String todoRegDate) {
		this.todoRegDate = todoRegDate;
	}

	public String getTodoModDate() {
		return todoModDate;
	}

	public void setTodoModDate(String todoModDate) {
		this.todoModDate = todoModDate;
	}

	public int getTodoDone() {
		return todoDone;
	}

	public void setTodoDone(int todoDone) {
		this.todoDone = todoDone;
	}
	
	
	
}
