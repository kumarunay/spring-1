package com.unytech.SpringJDBCEx;

import com.unytech.SpringJDBCEx.model.Student;
import com.unytech.SpringJDBCEx.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcExApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringJdbcExApplication.class, args);

		Student s= context.getBean(Student.class);
		s.setId(12);
		s.setName("nani");
		s.setMarks(77);

		StudentService service = context.getBean(StudentService.class);


		service.addStudent(s);

		List<Student> students= service.getStudent();
		System.out.println(students);
	}

}
