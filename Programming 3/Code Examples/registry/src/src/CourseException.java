public class CourseException extends Exception {
	private final Course course;

	public CourseException(Course course) {
		super();
		this.course = course;
	}
	public String getMessage() {
		return course.getName();
	}
	
}
