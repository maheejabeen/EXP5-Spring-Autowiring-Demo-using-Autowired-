package com.student2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Student {
	    private int id;
	    private String name;
	    private String gender;

	    @Autowired
	    private Certification certification;

	    public Student() {
	        id = 101;
	        name = "Mahika";
	        gender = "Female";
	    }

	    public void display() {
	        System.out.println("Student ID: " + id);
	        System.out.println("Name: " + name);
	        System.out.println("Gender: " + gender);
	        System.out.println("Certification: " + certification);
	    }
}
