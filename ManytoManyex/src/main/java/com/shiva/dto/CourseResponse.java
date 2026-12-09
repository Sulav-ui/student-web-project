package com.shiva.dto;

import lombok.Getter;
import lombok.Setter;

public class CourseResponse {

	public CourseResponse(int cid, String cname) {
		// TODO Auto-generated constructor stub
	}
	private Integer courseId;
	private String courseName;
	private String cfee;
	public Integer getCourseId() {
		return courseId;
	}
	public void setCourseId(Integer courseId) {
		this.courseId = courseId;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getCfee() {
		return cfee;
	}
	public void setCfee(String cfee) {
		this.cfee = cfee;
	}
	public CourseResponse(Integer courseId, String courseName, String cfee) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.cfee = cfee;
	}
	public CourseResponse() {
		// TODO Auto-generated constructor stub
	}
}
