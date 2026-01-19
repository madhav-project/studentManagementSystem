package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentID;
	private List<String> courses;

	public Student(String name, int age, String studentID) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentId(studentID)) {
			this.name = name;
			this.age = age;
			this.studentID = studentID;
			courses = new ArrayList<>();
		}
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println("Student enrolled to the " + course + " successfully!!!");
			} else {
				System.err.println("Student already enrolled to the course " + course);
			}
		}
	}

	public void printStudentInfo() {
		System.out.println("===== Student Information =====");
		System.out.println("Student Name = " + name);
		System.out.println("Student Age = " + age);
		System.out.println("Student ID = " + studentID);
		System.out.println("Student Courses = " + courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentID=" + studentID + ", courses=" + courses + "]";
	}

	// VALIDATION METHODS

	// validate the age
	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35) {
			return true;
		} else {
			System.err.println("Invalid age - Student age needs to be between 19 to 35");
			return false;
		}
	}

	// Validate name
	public boolean validateName(String name) {
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid name - Please enter alphabets only");
			return false;
		}
	}

	// validate student id
	public boolean validateStudentId(String studentID) {
		String studentIdRegex = "S-\\d+$";// S - 123
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentID);
		if (studentIdMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Student ID - use the format = S-123");
			return false;
		}
	}

	// validate course name
	public boolean validateCourseName(String courseName) {
		if (courseName.equalsIgnoreCase("Java") || courseName.equalsIgnoreCase("DSA")
				|| courseName.equalsIgnoreCase("DevOps") || courseName.equalsIgnoreCase("BigData")) {
			return true;
		} else {
			System.err.println("Invalid Course name " + courseName
					+ " - Please select from the list [Java, DSA, DevOps, BigData]");
			return false;
		}

	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentID() {
		return studentID;
	}

	public List<String> getCourses() {
		return courses;
	}

}
