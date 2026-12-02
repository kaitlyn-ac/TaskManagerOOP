package TaskManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages a collection of tasks and provides operations for adding, retrieving,
 * saving, loading, and deleting tasks.
 *
 * Acts as the central controller between the application and the data storage
 * component.
 *
 * Date: 2026-12-02
 *
 * @author Kaitlyn Curtis
 * @version 1.0
 */
public class TaskManager {

	/** Stores all tasks currently managed by the application. */
	private final List<Task> tasks;

	/** Handles file input and output operations for tasks. */
	private final DataStorage storage;

	/**
	 * Creates a new TaskManager with an empty task list and initializes the data
	 * storage component.
	 */
	public TaskManager() {
		this.tasks = new ArrayList<>();
		this.storage = new DataStorage();
	}

	/**
	 * Adds a task to the task collection.
	 *
	 * @param task the task to add
	 * @throws IllegalArgumentException if the task is null
	 */
	public void addTask(Task task) {
		// Prevent null tasks from being added
		if (task == null) {
			throw new IllegalArgumentException("Task cannot be null.");
		}
		tasks.add(task);
	}

	/**
	 * Returns a read-only view of all tasks.
	 *
	 * Returning an unmodifiable list protects the internal collection from being
	 * modified outside this class.
	 *
	 * @return an unmodifiable list of tasks
	 */
	public List<Task> getTasks() {
		// Prevent external modification of the task list
		return Collections.unmodifiableList(tasks);
	}

	/**
	 * Loads tasks from a file and appends them to the existing task collection.
	 *
	 * @param filePath the path of the file to load
	 * @throws IOException if an error occurs while loading
	 */
	public void loadTasks(String filePath) throws IOException {
		// Read tasks from the specified file
		List<Task> loaded = storage.loadTasks(filePath);

		// Append loaded tasks to the existing collection
		tasks.addAll(loaded);
	}

	/**
	 * Saves all current tasks to a file.
	 *
	 * @param filePath the destination file path
	 * @throws IOException if an error occurs while saving
	 */
	public void saveTasks(String filePath) throws IOException {
		// Delegate save operation to DataStorage
		storage.saveTasks(tasks, filePath);
	}

	/**
	 * Removes all tasks from the task collection.
	 */
	public void deleteAllTasks() {
		tasks.clear();
	}
}
