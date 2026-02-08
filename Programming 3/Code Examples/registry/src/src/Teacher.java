public class Teacher extends Person {
	/** like professor, teacher, etc. */
	private String title;   

	public Teacher(String na, String ne, int y) {
		super(na,ne,y);
		title = "assistant teacher";
	}  
	public void setTitle(String s) {
		title = s;
	}
	public String toString() {
		return super.toString() +", "+title;
	}
	public String greetings() {
	    return "Nice to meet you!";
	  }
	  

}  

