package com.example.studentapi.entity;

public class Student {
	private String name;
	private int rollno;
	private String email;
	private long contact;
	private double cgpa;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getContact() {
		return contact;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}

	public double getCgpa() {
		return cgpa;
	}

	public void setCgpa(double cgpa) {
		this.cgpa = cgpa;
	}

	public Student() {

	}

	public Student(String name, int rollno, String email, long contact, double cgpa) {
		this.name = name;
		this.rollno = rollno;
		this.email = email;
		this.contact = contact;
		this.cgpa = cgpa;
	}

	@Override
	public String toString() {
		return "StudentController [name=" + name + ", rollno=" + rollno + ", email=" + email
				+ ", contact=" + contact + ", cgpa=" + cgpa + "]";

}

}
