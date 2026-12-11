import java.util.Date;

public class Project {
	private String name;
	private Date start;
	private Date end;

	public Project(String name, Date start, Date end) {
		this.name = name;
		this.start = start;
		this.end = end;
	}

	public String getName() {
		return this.name;
	}

	public Date getStart() {
		return this.start;
	}

	public Date getEnd() {
		return this.end;
	}

	public long getDuration() {
		return end.getTime() - start.getTime();
	}

	public boolean isFinished() {
		return new Date().after(end);
	}
}