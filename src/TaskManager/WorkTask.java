package TaskManager;

/**
 * Represents a work-related task associated with a specific project. Extends
 * the Task class by adding project information.
 *
 * Date: 2026-12-02
 *
 * @author Kaitlyn Curtis
 * @version 1.0
 */
public class WorkTask extends Task {
	/** Name of the project associated with the work task. */
	private String workProject;

	/**
	 * Creates a work task with default values inherited from Task. Priority is set
	 * to Low and completion status is set to false.
	 *
	 * @param name    the name of the task
	 * @param project the associated project name
	 */
	public WorkTask(String name, String project) {
		super(name);
		this.workProject = project;
	}

	/**
	 * Creates a work task with custom values.
	 *
	 * @param name      the name of the task
	 * @param priority  the priority level
	 * @param completed the completion status
	 * @param project   the associated project name
	 */
	public WorkTask(String name, char priority, boolean completed, String project) {
		super(name, priority, completed);
		this.workProject = project;
	}

	/**
	 * Returns the associated project name.
	 *
	 * @return the project name
	 */
	public String getWorkProject() {
		return workProject;
	}

	/**
	 * Updates the associated project name.
	 *
	 * @param workProject the new project name
	 */
	public void setWorkProject(String workProject) {
		this.workProject = workProject;
	}

	/**
	 * Returns a formatted string containing the task details along with the
	 * associated project information.
	 *
	 * Demonstrates method overriding and polymorphism by extending the behavior of
	 * the parent class method.
	 *
	 * @return formatted work task details
	 */
	@Override
	public String getDetails() {
		return super.getDetails() + ", the related work project is " + workProject;
	}

}
