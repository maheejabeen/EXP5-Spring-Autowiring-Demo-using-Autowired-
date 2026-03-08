package com.student2;
import org.springframework.stereotype.Component;

@Component
public class Certification {

	    private int id;
	    private String name;
	    private String dateOfCompletion;

	    public Certification() {
	        id = 201;
	        name = "Java Programming";
	        dateOfCompletion = "2026";
	    }

	    public String toString() {
	        return id + " " + name + " " + dateOfCompletion;
	    }
}
