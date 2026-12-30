package workshop.animal.entity;

public abstract class Animal {
	protected int legs;

	public Animal(int legs) {
		this.legs = legs;
	}

	abstract void eat();

	void walk() {
		System.out.println("This animal walks on " + this.legs + " legs.");
	}

}
