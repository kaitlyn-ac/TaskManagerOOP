package TaskManager;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Provides the graphical user interface (GUI) for the Task Manager application
 * using Java Swing components.
 *
 * The interface allows users to:
 * <ul>
 * <li>Create general, work, and personal tasks</li>
 * <li>Assign priorities and completion status</li>
 * <li>View task details in a scrollable display area</li>
 * <li>Load tasks from a file</li>
 * <li>Save tasks to a file</li>
 * <li>Clear all tasks from memory</li>
 * </ul>
 *
 * This class demonstrates the use of Swing components including JFrame, JPanel,
 * JButton, JTextField, JTextArea, JComboBox, JCheckBox, JLabel, JScrollPane,
 * and JOptionPane. It also demonstrates event-driven programming through
 * ActionListeners and layout management using BorderLayout, GridLayout, and
 * FlowLayout.
 *
 * Date: 2026-12-02
 *
 * References: [1] Oracle, "Lesson: Using Swing Components," 2024. [Online].
 * Available:
 * https://docs.oracle.com/javase/tutorial/uiswing/components/index.html
 * [Accessed 29 November 2026].
 *
 * @author Kaitlyn Curtis
 * @version 1.0
 */
public class GUI extends JFrame {
	/** Required for serialization of the JFrame. */
	private static final long serialVersionUID = 1L;

	/** Default file used for saving and loading tasks. */
	private static final String DEFAULT_FILE = "tasks.txt";

	/** Reference to the TaskManager object that stores all tasks. */
	private final TaskManager manager;

	/** Text field used for entering the task name. */
	private final JTextField nameField;

	/** Drop-down menu for selecting the task type. */
	private final JComboBox<String> typeBox;

	/** Drop-down menu for selecting task priority. */
	private final JComboBox<Character> priorityBox;

	/** Check box indicating whether a task is completed. */
	private final JCheckBox completedBox;

	/** Text field for entering a project or category name. */
	private final JTextField detailField;

	/** Text field for specifying the task file path. */
	private final JTextField fileField;

	/** Text area used to display all tasks. */
	private final JTextArea displayArea;

	/**
	 * Constructs the Task Manager graphical user interface.
	 *
	 * @param manager the TaskManager object used to store and manage tasks
	 */
	public GUI(TaskManager manager) {
		// Store reference to task manager
		this.manager = manager;

		// Configure main window settings
		setTitle("Task Manager");
		setSize(620, 440);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout(8, 8));

		// Create input controls
		nameField = new JTextField(15);
		typeBox = new JComboBox<>(new String[] { "General", "Work", "Personal" });
		priorityBox = new JComboBox<>(new Character[] { 'L', 'M', 'H' });
		completedBox = new JCheckBox("Completed");
		detailField = new JTextField(15);
		fileField = new JTextField(DEFAULT_FILE, 14);

		// Area used to display all tasks
		displayArea = new JTextArea();
		displayArea.setEditable(false);

		// Create form panel using grid layout
		JPanel formPanel = new JPanel(new GridLayout(3, 4, 6, 6));

		// Add task name controls
		formPanel.add(new JLabel("Task Name:"));
		formPanel.add(nameField);

		// Add task type controls
		formPanel.add(new JLabel("Type:"));
		formPanel.add(typeBox);

		// Add priority controls
		formPanel.add(new JLabel("Priority (L/M/H):"));
		formPanel.add(priorityBox);

		// Add project/category field
		formPanel.add(new JLabel("Project / Category:"));
		formPanel.add(detailField);

		// Add completed checkbox and file selection field
		formPanel.add(completedBox);
		formPanel.add(new JLabel("File:"));
		formPanel.add(fileField);

		// Button used to add a task
		JButton addButton = new JButton("Add Task");
		formPanel.add(addButton);

		// Panel containing file and list actions
		JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		JButton clearButton = new JButton("Clear List");
		JButton loadButton = new JButton("Load from File");
		JButton saveButton = new JButton("Save to File");
		actionPanel.add(clearButton);
		actionPanel.add(loadButton);
		actionPanel.add(saveButton);

		// Add components to main window regions
		add(formPanel, BorderLayout.NORTH);
		add(new JScrollPane(displayArea), BorderLayout.CENTER);
		add(actionPanel, BorderLayout.SOUTH);

		// Register button event handlers
		addButton.addActionListener(e -> handleAddTask());
		clearButton.addActionListener(e -> handleDeleteTasks());
		loadButton.addActionListener(e -> handleLoadTasks());
		saveButton.addActionListener(e -> handleSaveTasks());

		// Display current tasks when application starts
		refreshDisplay();
	}

	/**
	 * Creates and adds a new task based on user input. Validates the input fields
	 * and creates the appropriate task subtype before adding it to the task
	 * manager.
	 */
	private void handleAddTask() {
		// Retrieve values from GUI controls
		String name = nameField.getText().trim();
		String taskType = detailField.getText().trim();
		char priority = (Character) priorityBox.getSelectedItem();
		boolean completed = completedBox.isSelected();
		String type = (String) typeBox.getSelectedItem();

		// Validate task name
		if (name.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please enter a task name.", "Input Error",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		// Require project/category for work and personal tasks
		if (("Personal".equals(type)) && taskType.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please enter a category for " + type + " tasks.", "Input Error",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		// Require project/category for work and personal tasks
		if ("Work".equals(type) && taskType.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please enter a project for " + type + " tasks.", "Input Error",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		Task task;

		// Create appropriate task object using polymorphism
		if ("Work".equals(type)) {
			if (priority == 'L' && !completed) {
				task = new WorkTask(name, taskType);
			} else {
				task = new WorkTask(name, priority, completed, taskType);
			}
		} else if ("Personal".equals(type)) {
			if (priority == 'L' && !completed) {
				task = new PersonalTask(name, taskType);
			} else {
				task = new PersonalTask(name, priority, completed, taskType);
			}
		} else {
			if (priority == 'L' && !completed) {
				task = new Task(name);
			} else {
				task = new Task(name, priority, completed);
			}
		}

		// Add task to manager
		manager.addTask(task);

		// Clear form fields after successful submission
		resetForm();

		// Refresh displayed task list
		refreshDisplay();
	}

	private void resetForm() {
		nameField.setText("");
		detailField.setText("");
		typeBox.setSelectedIndex(0);
		priorityBox.setSelectedIndex(0);
		completedBox.setSelected(false);
	}

	/**
	 * Loads tasks from the file specified in the file field. Displays a success or
	 * error message depending on the outcome.
	 */
	private void handleLoadTasks() {
		String filePath = fileField.getText().trim();

		// Validate file name input
		if (filePath.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please enter a file name.", "File Error", JOptionPane.WARNING_MESSAGE);
			return;
		}
		try {
			// Load tasks into manager
			manager.loadTasks(filePath);

			// Update task display
			refreshDisplay();
			JOptionPane.showMessageDialog(this, "Appended tasks from " + filePath);
		} catch (IOException ex) {
			// Handle file loading errors
			JOptionPane.showMessageDialog(this, "Error loading file: " + ex.getMessage(), "I/O Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Saves all current tasks to the file specified in the file field. Displays a
	 * success or error message depending on the outcome.
	 */
	private void handleSaveTasks() {
		String filePath = fileField.getText().trim();

		// Validate file name input
		if (filePath.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Please enter a file name.", "File Error", JOptionPane.WARNING_MESSAGE);
			return;
		}

		// Confirm that the user wants to continue because
		// saving may overwrite existing file contents
		int choice = JOptionPane.showConfirmDialog(this,
				"Saving may overwrite existing contents in \"" + filePath + "\". Do you want to continue?",
				"Confirm Save", JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);

		// Stop the save operation if the user cancels
		if (choice != JOptionPane.OK_OPTION) {
			return;
		}

		try {
			// Save tasks using TaskManager
			manager.saveTasks(filePath);
			JOptionPane.showMessageDialog(this, "Saved tasks to " + filePath);
		} catch (IOException ex) {
			// Handle save errors
			JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage(), "I/O Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Removes all tasks from the task manager and updates the display.
	 */
	private void handleDeleteTasks() {
		manager.deleteAllTasks();
		refreshDisplay();
	}

	/**
	 * Refreshes the task display area by rebuilding the task list from the current
	 * contents of the TaskManager.
	 */
	private void refreshDisplay() {
		StringBuilder sb = new StringBuilder();

		// Display details of every task
		for (Task task : manager.getTasks()) {
			sb.append(task.getDetails()).append("\n");
		}
		displayArea.setText(sb.toString());
	}

}
