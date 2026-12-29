package mylab.student.entity;
import mylab.student.exception.InvalidGradeException;

public class Student {
	private String studentId;
	private String name;
	private String major;
	private int grade;
	
	public Student() {}
	
	public Student(String name, String major, int grade) {
		this.studentId = "00000000";
		this.name = name;
		this.major = major;
		this.grade = grade;
	}
	
	public Student(String studentId, String name, String major, int grade) {
		this.studentId = studentId;
		this.name = name;
		this.major = major;
		this.grade = grade;
	}
	
	//getter setter
	//studentId
	public String getStudentId() {
		return studentId;
	}
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	//getName
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	//major
	public String getMajor() {
		return major;
	}
	public void setMajor(String major) {
		this.major = major;
	}
	//grade
	public int getGrade() {
		return grade;
	}
	public void setGrade(int grade) throws InvalidGradeException {
		if(grade > 4 || grade < 1) {
			throw new InvalidGradeException("학년은 1~4 사이의 값이어야 합니다.");
		}else {
			this.grade = grade;
		}
		
	}
	
	//method
}
