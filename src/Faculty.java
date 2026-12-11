import java.util.ArrayList;
import java.util.List;

public class Faculty {
	Employee dean;
	private String name;
	private List<Institute> institutes;

	public Faculty(String name) {
		this.name = name;
		this.institutes = new ArrayList<>();
	}

	public String getName() {
		return this.name;
	}

	public void addInstitute(Institute institute) {
		this.institutes.add(institute);
	}

	public List<Institute> getInstitutes() {
		return this.institutes;
	}

	public void setDean(Employee dean) {
		this.dean = dean;
	}

	public Employee getDean() {
		return this.dean;
	}
}