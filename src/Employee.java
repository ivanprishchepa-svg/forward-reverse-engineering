public abstract class Employee {
	private int ssNo;
	private String name;
	private String email;
	private static int counter = 0; // сделал static, как в диаграмме

	public Employee(int ssNo, String name, String email) {
		this.ssNo = ssNo;
		this.name = name;
		this.email = email;
		counter++;
	}

	public Employee() {
	}

	public int getSsNo() {           // исправлена опечатка gatSsNo
		return this.ssNo;
	}

	public String getName() {
		return this.name;
	}

	public String getEmail() {
		return this.email;
	}

	public static int getCounter() { // static, т.к. counter общий
		return counter;
	}
}