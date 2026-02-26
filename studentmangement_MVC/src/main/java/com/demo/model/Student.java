package com.demo.model;

public class Student {

	private int id;
	private String name;
	private String email;
	private String password;
	private String course;
	private long mobile_no;
	
	
	public Student() {
		super();
	}


	public Student(String name, String email, String password, String course, long mobile_no) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.course = course;
		this.mobile_no = mobile_no;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getCourse() {
		return course;
	}


	public void setCourse(String course) {
		this.course = course;
	}


	public long getMobile_no() {
		return mobile_no;
	}


	public void setMobile_no(long mobile_no) {
		this.mobile_no = mobile_no;
	}


	@Override
	public String toString() {
		return "StudentService [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password
				+ ", course=" + course + ", mobile_no=" + mobile_no + "]";
	}



	
}
