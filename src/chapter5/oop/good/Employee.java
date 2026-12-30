package chapter5.oop.good;
/*
 * Abstract이기 때문에
 * Employee emp = new Employee(); 를 할 수 없다. (X)
 * Employee mgr = new Manager(); 이건 가능 (O)
 */
public abstract class Employee {

	private String name;
	protected double salary;

	public Employee() {
		super();
	}

	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}

	public String getName() {
		return this.name;
	}

	public double getSalary() {
		return this.salary;
	}

	public abstract void manageSalary(double rate);
}