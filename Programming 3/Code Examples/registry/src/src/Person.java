/** Person class. Abstract, so no instance can be created from it */
public abstract class Person {
	private final String name; private final String neptun;
	private final int yob; // Year Of Birth

	public Person(String na, String ne, int y) {
		name = na; neptun = ne; yob = y; 
	}

	public String getName() { return name; }
	public String getNeptun() { return neptun; }
	public int getYob() { return yob; }
	public String toString() {
		return name+" ("+neptun+") "+yob;
	}

	private double weight; 
	public double getWeight() { return weight; }
	protected void setWeight(double w) { // setter
		weight = w;
	}
	/** abstract method, returns the person's own greeting text */
	abstract public String greetings();

}  
