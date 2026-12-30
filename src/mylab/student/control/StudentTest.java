package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {
	public static void main(String[] args) {
		// Instantiate new Student
		Student student = new Student("1234", "김민수", "컴퓨터공학", 3);
		
		// Print student
		System.out.println("학생 1");
		System.out.println(student);
		
		// Attempt to change grade to invalid value
		System.out.println("학생 1 학년을 5학년으로 변경 시도");
		try {
			student.setGrade(5);
		} catch (InvalidGradeException e) {
			System.out.println(e.getMessage());
		}
		
		// Check changes
		System.out.println("학생 1");
		System.out.println(student);
		
		System.out.println();
		
		// Attempt to create new Student object with invalid grade
		System.out.println("학생 2 생성 시도 (0학년)");
		Student student2 = new Student("1235", "김민지", "컴퓨터공학", 0);
		System.out.println("학생 2 출력 시도");
		System.out.println(student2);
		
		/*
		 * 학생 2 생성 시도 (0학년)
		 * 출력 결과:
		 * 	학생 생성 미완료: 학년은 1~4 사이의 값이어야 합니다.
		 * 	학생 2 출력 시도
		 * 	학생: null	학번: null
		 * 	null 1학년
		 */
	}

}
