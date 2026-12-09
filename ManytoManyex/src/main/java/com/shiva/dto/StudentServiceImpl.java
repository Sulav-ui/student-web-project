package com.shiva.dto;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shiva.entity.Course;
import com.shiva.entity.Student;
import com.shiva.repo.CourseRepository;
import com.shiva.repo.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository stuRepo;
	
	@Autowired
	private CourseRepository courseRepo;
	
	@Override
	public StudentResponse createStudent(StudentRequest request) {
		// TODO Auto-generated method stub
		Student st=new Student();
		st.setSname(request.getStudentName());
		
		List<Course> setCourse = courseRepo.findAllById(request.getCourseIds()).stream().collect(Collectors.toList());
		
		if(setCourse.size()!=request.getCourseIds().size())
		{
			throw new RuntimeException("One or More courses not found");
		}
		List<CourseResponse> setCourseResponse = setCourse.stream()
		        .map(course -> new CourseResponse(
		                course.getCid(),
		                course.getCname()
		        ))
		        .toList();		
		st.setCourses(setCourse);
		Student saveResponse = stuRepo.save(st);
		
		StudentResponse response=new StudentResponse();
		response.setStudentName(saveResponse.getSname());
		response.setCourses(setCourseResponse);
		return response;
	}

}
