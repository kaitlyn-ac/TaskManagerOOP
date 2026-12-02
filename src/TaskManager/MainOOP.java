package TaskManager;

import javax.swing.SwingUtilities;

/**
 * Entry point for the Task Manager application.
 *
 * Creates the TaskManager object and launches the graphical user interface
 * (GUI) using the Swing Event Dispatch Thread to ensure thread-safe interaction
 * with Swing components.
 *
 * This class demonstrates the use of SwingUtilities.invokeLater() for proper
 * Swing application startup.
 *
 * Date: 2026-12-02
 *
 * References: [1] Oracle, "Creating a GUI With Swing," 2024. [Online].
 * Available: https://docs.oracle.com/javase/tutorial/uiswing/index.html
 * [Accessed 29 November 2026].
 *
 * @author Kaitlyn Curtis
 * @version 1.0
 */
public class MainOOP {

	/**
	 * Starts the Task Manager application.
	 *
	 * @param args command-line arguments (not used)
	 */
	public static void main(String[] args) {
		// Create and display the GUI on the Swing
		// Event Dispatch Thread (EDT)
		SwingUtilities.invokeLater(() -> {
			// Create the application's task manager
			TaskManager manager = new TaskManager();
			// Create and display the main application window
			new GUI(manager).setVisible(true);
		});
	}
}
