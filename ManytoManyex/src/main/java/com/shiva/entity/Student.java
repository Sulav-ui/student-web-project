package com.shiva.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

@Entity

public class Student {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int sid;
	private String sname;
	
	 @ManyToMany
	    @JoinTable(
	        name = "student_course",

	        joinColumns = @JoinColumn(
	            name = "student_id"
	        ),

	        inverseJoinColumns = @JoinColumn(
	            name = "course_id"
	        )
	    )
	    private List<Course> courses = new ArrayList<>();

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

	 public List<Course> getCourses() {
		 return courses;
	 }

	 public void setCourses(List<Course> courses) {
		 this.courses = courses;
	 }
	 
	 
	 
	 
	 
	}
	

