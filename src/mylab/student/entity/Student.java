package mylab.student.entity;

import mylab.student.exception.InvalidGradeException;

public class Student {
	private String studentId, name, major;
	private int grade;

	// Default constructor
	public Student() {
	}

	// Overloaded constructor
	public Student(String studentId, String name, String major, int grade) {
		try {
			setGrade(grade); // Use setter to validate grade first
			this.studentId = studentId; // If grade is invalid, all fields get initialized as null
			this.name = name;
			this.major = major;
		} catch (Exception e) {
			System.out.println("학생 생성 미완료: " + e.getMessage());
			this.grade = 1; // set incomplete object instance grade to 1 by default
		}
	}

	// getters and setters
	public String getStudentId() {
		return studentId;
	}

	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public int getGrade() {
		return grade;
	}

	// Validate grade
	public void setGrade(int grade) throws InvalidGradeException {
		if (grade < 1 || grade > 4) // Check for values outside valid range
			throw new InvalidGradeException("학년은 1~4 사이의 값이어야 합니다."); // throw error
		this.grade = grade;
	}
	
	/* Format printing of Student object as below
	 * 학생: 김민수	학번: 1234
	 * 컴퓨터공학 3학년
	 */
	@Override
	public String toString() {
		return "학생: " + this.getName() + "\t학번: " + this.getStudentId() +
				"\n" + this.getMajor() + " " + this.getGrade() + "학년";
	}

}
