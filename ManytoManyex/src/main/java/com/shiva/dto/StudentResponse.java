package com.shiva.dto;

import java.util.List;

import com.shiva.entity.Course;

import lombok.Getter;
import lombok.Setter;

public class StudentResponse {
private int sid;
private String studentName;
private String email;
private List<CourseResponse> courses;
public int getSid() {
	return sid;
}
public void setSid(int sid) {
	this.sid = sid;
}
public String getStudentName() {
	return studentName;
}
public void setStudentName(String studentName) {
	this.studentName = studentName;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public List<CourseResponse> getCourses() {
	return courses;
}
public void setCourses(List<CourseResponse> courses) {
	this.courses = courses;
}


}
