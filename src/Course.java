public class Course {
	private String name;
	private int id;
	private float hours;

	public Course(String name, int id, float hours) {
		this.name = name;
		this.id = id;
		this.hours = hours;
	}

	public String getName() {
		return this.name;
	}

	public int getId() {
		return this.id;
	}

	public float getHours() {
		return this.hours;
	}
}