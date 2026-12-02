package TaskManager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Unit tests for the TaskManager application.
 *
 * Tests are organized into three categories:
 * <ul>
 * <li>Valid data scenarios</li>
 * <li>Invalid data scenarios</li>
 * <li>Combined valid and invalid data scenarios</li>
 * </ul>
 *
 * These tests verify task creation, inheritance, polymorphism, file
 * persistence, exception handling, and data validation.
 *
 * Date: 2026-12-02
 *
 * @author Kaitlyn Curtis
 * @version 1.0
 */
class TaskManagerTest {

	/** Instance of TaskManager used during testing. */
	private TaskManager manager;

	/** Temporary directory automatically created for file-based tests. */
	@TempDir
	Path tempDir;

	/**
	 * Creates a new TaskManager before each test runs to ensure tests remain
	 * independent of one another.
	 */
	@BeforeEach
	void setUp() {
		manager = new TaskManager();
	}

	/**
	 * Verifies creation of Task, WorkTask, and PersonalTask objects using both
	 * default and custom constructors.
	 *
	 * Also validates inheritance and polymorphic behavior through the getDetails()
	 * method.
	 */
	@Test
	void testValidDefaultAndCustomConstructorsAndPolymorphism() {
		// Create tasks using both default and custom constructors
		Task generalDefault = new Task("Review slides");
		Task generalCustom = new Task("Submit assignment", 'H', true);
		WorkTask workDefault = new WorkTask("Build API", "Capstone");
		WorkTask workCustom = new WorkTask("Write tests", 'M', false, "CST8284");
		PersonalTask personalDefault = new PersonalTask("Buy groceries", "Errands");
		PersonalTask personalCustom = new PersonalTask("Gym session", 'L', true, "Health");

		// Add all task types to the manager
		manager.addTask(generalDefault);
		manager.addTask(generalCustom);
		manager.addTask(workDefault);
		manager.addTask(workCustom);
		manager.addTask(personalDefault);
		manager.addTask(personalCustom);

		List<Task> tasks = manager.getTasks();

		// Verify all tasks were added successfully
		assertEquals(6, tasks.size());

		// Verify default constructor values
		assertEquals('L', generalDefault.getPriority());
		assertFalse(generalDefault.isCompleted());

		// Verify task details formatting
		assertTrue(generalDefault.getDetails().contains("Review slides"));
		assertTrue(generalDefault.getDetails().contains("not completed"));

		// Verify custom constructor values
		assertEquals('H', generalCustom.getPriority());
		assertTrue(generalCustom.isCompleted());
		assertTrue(generalCustom.getDetails().contains("completed"));

		// Verify overridden getDetails() methods
		assertTrue(workDefault.getDetails().contains("Capstone"));
		assertTrue(workCustom.getDetails().contains("CST8284"));
		assertTrue(personalDefault.getDetails().contains("Errands"));
		assertTrue(personalCustom.getDetails().contains("Health"));
	}

	/**
	 * Verifies that tasks can be saved to a file and later loaded. Also confirms
	 * that loading appends tasks to the existing list.
	 *
	 * @throws IOException if a file operation fails
	 */
	@Test
	void testValidSaveAndAppendLoadRoundTrip() throws IOException {
		Path saveFile = tempDir.resolve("tasks_test.txt");

		// Add sample tasks and save them
		manager.addTask(new WorkTask("Lab 1", 'H', false, "CST8284"));
		manager.addTask(new PersonalTask("Dentist", 'M', false, "Health"));
		manager.saveTasks(saveFile.toString());

		// Verify save file was created
		assertTrue(Files.exists(saveFile));

		// Remove tasks from memory before testing load
		manager.deleteAllTasks();
		assertEquals(0, manager.getTasks().size());

		// Load tasks once
		manager.loadTasks(saveFile.toString());
		assertEquals(2, manager.getTasks().size());

		// Load again to verify append behavior
		manager.loadTasks(saveFile.toString());
		assertEquals(4, manager.getTasks().size());
	}

	/**
	 * Verifies that attempting to add a null task throws an
	 * IllegalArgumentException.
	 */
	@Test
	void testInvalidNullTaskThrowsException() {
		assertThrows(IllegalArgumentException.class, () -> manager.addTask(null));
		assertEquals(0, manager.getTasks().size());
	}

	/**
	 * Verifies that loading a non-existent file results in a FileNotFoundException.
	 */
	@Test
	void testInvalidMissingFileThrowsFileNotFoundException() {
		Path missingFile = tempDir.resolve("does_not_exist.txt");
		assertThrows(FileNotFoundException.class, () -> manager.loadTasks(missingFile.toString()));
	}

	/**
	 * Verifies that valid records are loaded while malformed records are ignored
	 * during file processing.
	 *
	 * @throws IOException if a file operation fails
	 */
	@Test
	void testCombinedValidAndMalformedLinesInFilePlusNewTask() throws IOException {
		Path mixedFile = tempDir.resolve("mixed_tasks.txt");

		// Create a file containing both valid and invalid records
		String content = String.join(System.lineSeparator(), "", "   ", "BADLINE", "TASK|   ", "TASK|Valid short task",
				"WORK|Lab 2|H|true|CST8284", "WORK|MissingPriority||false|ProjX", "PERSONAL|Grocery run|Errands");
		Files.writeString(mixedFile, content);

		// Load tasks from the mixed data file
		manager.loadTasks(mixedFile.toString());

		// Only the 3 valid lines should be loaded; blank/invalid lines are skipped
		assertEquals(3, manager.getTasks().size());
		assertTrue(manager.getTasks().get(0).getDetails().contains("Valid short task"));
		assertTrue(manager.getTasks().get(1).getDetails().contains("Lab 2"));
		assertTrue(manager.getTasks().get(2).getDetails().contains("Grocery run"));

		// Add another valid task after loading mixed file
		manager.addTask(new Task("Follow-up task", 'M', false));
		assertEquals(4, manager.getTasks().size());
	}
}
