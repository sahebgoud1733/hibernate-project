package com.kodnest.firstHibernateProject;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="hiber_tab")
public class Student {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	@Column
	String name;
	@Column
	int marks;
	@Column
	String mail;
	
	 public Student() {
	    }
public Student(int id, String name, int marks, String mail) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
		this.mail = mail;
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

public int getMarks() {
	return marks;
}

public void setMarks(int marks) {
	this.marks = marks;
}

public String getMail() {
	return mail;
}

public void setMail(String mail) {
	this.mail = mail;
}


@Override
public String toString() {
	return "student [id=" + id + ", name=" + name + ", marks=" + marks + ", mail=" + mail + "]";
}

@Override
public int hashCode() {
	return Objects.hash(id, mail, marks, name);
}

@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Student other = (Student) obj;
	return id == other.id && Objects.equals(mail, other.mail) && marks == other.marks
			&& Objects.equals(name, other.name);
}

public Student(String name, int marks, String mail) {
	super();
	this.name = name;
	this.marks = marks;
	this.mail = mail;
}

public static void main(String[] args) {
	
}
}

