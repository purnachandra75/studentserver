package com.example.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/student")
public class StudentController {
	
	@RequestMapping("/getstudent")
	public String getStudents() {
		System.out.println("get student records...!!");
		return "Student Records";
	}

}
