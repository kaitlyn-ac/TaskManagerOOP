package TaskManager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles the saving and loading of task data from text files. Tasks are stored
 * in a pipe-delimited format that supports Task, WorkTask, and PersonalTask
 * objects.
 *
 * Date: 2026-12-02
 *
 * @author Kaitlyn Curtis
 * @version 1.0
 */
public class DataStorage {

	/**
	 * Saves all tasks to the specified file.
	 *
	 * Each task is converted into a pipe-delimited format before being written to
	 * the file.
	 *
	 * @param tasks    the list of tasks to save
	 * @param filePath the destination file path
	 * @throws IOException if an error occurs while writing the file
	 */
	public void saveTasks(List<Task> tasks, String filePath) throws IOException {
		// Create writer and automatically close it when finished
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
			// Process each task in the collection
			for (Task task : tasks) {
				String line;

				// Save work tasks with project information
				if (task instanceof WorkTask) {
					WorkTask wt = (WorkTask) task;
					line = String.join("|", "WORK", wt.getName(), String.valueOf(wt.getPriority()),
							String.valueOf(wt.isCompleted()), wt.getWorkProject());
					// Save personal tasks with category information
				} else if (task instanceof PersonalTask) {
					PersonalTask pt = (PersonalTask) task;
					line = String.join("|", "PERSONAL", pt.getName(), String.valueOf(pt.getPriority()),
							String.valueOf(pt.isCompleted()), pt.getCategory());
					// Save general tasks
				} else {
					line = String.join("|", "TASK", task.getName(), String.valueOf(task.getPriority()),
							String.valueOf(task.isCompleted()));
				}

				// Write task record to file
				writer.write(line);
				writer.newLine();
			}
		}
	}

	/**
	 * Loads tasks from the specified file and returns them as a list of Task
	 * objects.
	 *
	 * Supports both default and custom constructor formats for each task type.
	 *
	 * @param filePath the file containing task data
	 * @return a list of loaded tasks
	 * @throws IOException if an error occurs while reading the file
	 */
	public List<Task> loadTasks(String filePath) throws IOException {
		// Stores the tasks loaded from the file
		List<Task> loadedTasks = new ArrayList<>();

		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;

			// Read file one line at a time
			while ((line = reader.readLine()) != null) {
				// Skip blank lines
				if (line.trim().isEmpty()) {
					continue;
				}

				// Split the line into individual fields
				String[] parts = line.split("\\|");

				// Skip malformed records
				if (parts.length < 2) {
					continue;
				}

				String type = parts[0].trim();
				String name = parts[1].trim();

				// Task name is required
				if (name.isEmpty()) {
					continue;
				}

				// Allows for general task constructor with only name
				if ("TASK".equals(type) && parts.length == 2) {
					loadedTasks.add(new Task(name));
					// Allows for work task constructor with only name and project given
				} else if ("WORK".equals(type) && parts.length == 3 && hasNonEmpty(parts, 2)) {
					loadedTasks.add(new WorkTask(name, parts[2].trim()));
					// Allows for personal task constructor with only name and category
				} else if ("PERSONAL".equals(type) && parts.length == 3 && hasNonEmpty(parts, 2)) {
					loadedTasks.add(new PersonalTask(name, parts[2].trim()));
					// Allows for general task with extended constructor parameters
				} else if ("TASK".equals(type) && parts.length >= 4 && hasNonEmpty(parts, 2, 3)) {
					loadedTasks.add(new Task(name, parts[2].trim().charAt(0), Boolean.parseBoolean(parts[3].trim())));
					// Allows for work task with extended constructor parameters
				} else if ("WORK".equals(type) && parts.length == 5 && hasNonEmpty(parts, 2, 3, 4)) {
					loadedTasks.add(new WorkTask(name, parts[2].trim().charAt(0), Boolean.parseBoolean(parts[3].trim()),
							parts[4].trim()));
					// Allows for personal task with extended constructor parameters
				} else if ("PERSONAL".equals(type) && parts.length == 5 && hasNonEmpty(parts, 2, 3, 4)) {
					loadedTasks.add(new PersonalTask(name, parts[2].trim().charAt(0),
							Boolean.parseBoolean(parts[3].trim()), parts[4].trim()));
				}
			}
		} catch (FileNotFoundException e) {
			// Provide a more descriptive file-not-found message
			throw new FileNotFoundException("Save file not found: " + filePath);
		} catch (ArrayIndexOutOfBoundsException e) {
			// Handle malformed task records
			throw new IOException("Malformed task line in file: " + filePath, e);
		}

		return loadedTasks;
	}

	/**
	 * Verifies that the specified array indices contain non-empty values.
	 *
	 * @param parts   the array being validated
	 * @param indices the positions to check
	 * @return true if all specified elements exist and contain non-empty values;
	 *         otherwise false
	 */
	private boolean hasNonEmpty(String[] parts, int... indices) {
		// Check each requested index
		for (int index : indices) {
			if (index < 0 || index >= parts.length || parts[index].trim().isEmpty()) {
				return false;
			}
		}
		return true;
	}
}