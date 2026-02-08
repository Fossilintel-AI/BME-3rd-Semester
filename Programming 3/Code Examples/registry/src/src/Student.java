public class Student extends Person {
	/** average of the marks, weighted by credits */
	private double average;
	/** all credits gain so far */
	private int credits;
	public Student(String na, String ne, int y) {
		super(na, ne, y);
		average = 0.0; credits = 0;
	}
	public void addMark(int mark, int credit) {
		average = (average*credits + mark*credit) /
				(credits+credit);
		credits += credit;
	}
	public String toString() {
		return super.toString() +", "+average+", "+credits;
	}
	public String greetings() {
	    return "Hello!";
	  }

}  


