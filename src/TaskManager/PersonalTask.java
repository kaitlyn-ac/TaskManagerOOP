package TaskManager;

/**
 * Represents a personal task associated with a specific category. Extends the
 * Task class by adding category information.
 *
 * Date: 2026-12-02
 *
 * @author Kaitlyn Curtis
 * @version 1.0
 */
public class PersonalTask extends Task {

	/** Category associated with the personal task. */
	private String category;

	/**
	 * Creates a personal task with default values inherited from Task. Priority is
	 * set to Low and completion status is set to false.
	 *
	 * @param name     the name of the task
	 * @param category the category associated with the task
	 */
	public PersonalTask(String name, String category) {
		super(name);
		this.category = category;
	}

	/**
	 * Creates a personal task with custom values.
	 *
	 * @param name      the name of the task
	 * @param priority  the priority level
	 * @param completed the completion status
	 * @param category  the category associated with the task
	 */
	public PersonalTask(String name, char priority, boolean completed, String category) {
		super(name, priority, completed);
		this.category = category;
	}

	/**
	 * Returns the task category.
	 *
	 * @return the category name
	 */
	public String getCategory() {
		return category;
	}

	/**
	 * Updates the task category.
	 *
	 * @param category the new category name
	 */
	public void setCategory(String category) {
		this.category = category;
	}

	/*
	 * Returns a formatted string containing the task details along with its
	 * category information.
	 *
	 * Demonstrates method overriding and polymorphism by extending the behavior of
	 * the parent class method.
	 *
	 * @return formatted personal task details
	 */
	@Override
	public String getDetails() {
		return super.getDetails() + ", the category of this personal task is " + category;
	}

}
