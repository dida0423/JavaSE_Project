package chapter5.oop.good;

import javax.swing.text.html.HTMLDocument.HTMLReader.IsindexAction;

public class FlexibleCompanyDemo {
	public static void main(String[] args) {
		// Cannot instantiate the type Employee
		// Employee emp = new Employee();

		// polymorphism
		Employee mereClerk1 = new MereClerk("철수", 100); // Only access Employee methods
		MereClerk mc = (MereClerk) mereClerk1; // type casting

		MereClerk mereClerk2 = new MereClerk("영희", 100);
		Manager manager = new Manager("홍길동", 200, "인사부");
		Employee manager2 = new Manager("둘리", 300, "기획부");

		// Heterogeneous Collection
		Employee[] emps = new Employee[4];
		emps[0] = mc;
		emps[1] = mereClerk2;
		emps[2] = manager;
		emps[3] = manager2;

		System.out.println(manager.getDepartment() + " " + manager.getName() + " " + manager.getSalary());
		System.out
				.println(((Manager) manager2).getDepartment() + " " + manager2.getName() + " " + manager2.getSalary());
		System.out.println();

		System.out.println("현재 월급입니다.");

//        System.out.println(mereClerk1.getName() + "의 현재 월급은 " + mereClerk1.getSalary() + " 만원 입니다.");
//        System.out.println(mereClerk2.getName() + "의 현재 월급은 " + mereClerk2.getSalary() + " 만원 입니다.");
//        System.out.println(manager.getName() + "의 현재 월급은 " + manager.getSalary() + " 만원 입니다.");
		for (Employee emp : emps) { // Using Heterogeneous Collection
			if (emp instanceof Manager)
				System.out.print("부서명 " + ((Manager) emp).getDepartment() + " 관리자 ");
			System.out.println(emp.getName() + "의 현재 월급은 " + emp.getSalary() + " 만원 입니다.");
		}

		System.out.println("");

		System.out.println("올린 후의 월급입니다.");

		for (Employee emp : emps) { // Using Heterogeneous Collection
			emp.manageSalary(10);
			System.out.println(emp.getName() + "의 현재 월급은 " + emp.getSalary() + " 만원 입니다.");
		}
//		mereClerk1.manageSalary(10);
//		System.out.println(mereClerk1.getName() + "의 현재 월급은 " + mereClerk1.getSalary() + " 만원 입니다.");
//
//		mereClerk2.manageSalary(10);
//		System.out.println(mereClerk2.getName() + "의 현재 월급은 " + mereClerk2.getSalary() + " 만원 입니다.");
//
//		manager.manageSalary(10);
//		System.out.println(manager.getName() + "의 현재 월급은 " + manager.getSalary() + " 만원 입니다.");

	}
}
