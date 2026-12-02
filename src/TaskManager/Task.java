package TaskManager;

/**
 * Represents a general task with a name, priority level, and completion status.
 * 
 * Date: 2026-12-02
 * 
 * @author Kaitlyn Curtis
 * @version 1.0
 * 
 */
public class Task {
	/** Name of the task. */
	private String name;

	/** Priority level of the task (L = Low, M = Medium, H = High). */
	private char priority;

	/** Indicates whether the task has been completed. */
	private boolean completed;

	/**
	 * Creates a task with default values. Priority is set to Low and completion
	 * status is set to false.
	 *
	 * @param name the name of the task
	 */
	public Task(String name) {
		this.name = name;
		this.priority = 'L';
		this.completed = false;
	}

	/**
	 * Creates a task with custom values.
	 *
	 * @param name      the name of the task
	 * @param priority  the priority level
	 * @param completed the completion status
	 */
	public Task(String name, char priority, boolean completed) {
		this.name = name;
		this.priority = priority;
		this.completed = completed;
	}

	/**
	 * Returns the task name.
	 *
	 * @return the task name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Updates the task name.
	 *
	 * @param name the new task name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Returns the task priority.
	 *
	 * @return the task priority level
	 */
	public char getPriority() {
		return priority;
	}

	/**
	 * Updates the task priority.
	 *
	 * @param priority the new priority level
	 */
	public void setPriority(char priority) {
		this.priority = priority;
	}

	/**
	 * Returns the task completion status.
	 *
	 * @return true if completed, otherwise false
	 */
	public boolean isCompleted() {
		return completed;
	}

	/**
	 * Updates the task completion status.
	 *
	 * @param completed the new completion status
	 */
	public void setCompleted(boolean completed) {
		this.completed = completed;
	}

	/**
	 * Returns a formatted string containing the task details. This method has been
	 * overridden by subclasses to provide additional information.
	 *
	 * @return formatted task details
	 */
	public String getDetails() {
		// Determine the text representation of the completion status
		String status = "not completed";
		if (completed) {
			status = "completed";
		}
		// Return a formatted description of the task
		return "Task name is " + name + ", priority is " + priority + ", completion status is " + status;
	}

}
