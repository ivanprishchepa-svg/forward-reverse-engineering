import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
	private String fieldOfStudy;
	private List<Institute> attachedInstitutes;
	private List<Participation> participations;

	public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
		super(ssNo, name, email);
		this.fieldOfStudy = fieldOfStudy;
		this.attachedInstitutes = new ArrayList<>();
		this.participations = new ArrayList<>();
	}

	public String getFieldOfStudy() {
		return fieldOfStudy;
	}

	public void attachToInstitute(Institute institute) {
		attachedInstitutes.add(institute);
	}

	public void detachFromInstitute(Institute institute) {
		attachedInstitutes.remove(institute);
	}

	public List<Institute> getAttachedInstitutes() {
		return attachedInstitutes;
	}

	public void joinProject(Project project, int hours) {
		participations.add(new Participation(this, project, hours));
	}

	public List<Participation> getParticipations() {
		return participations;
	}
}