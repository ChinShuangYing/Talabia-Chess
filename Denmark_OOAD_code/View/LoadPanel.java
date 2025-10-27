package View;
import Controller.*;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.io.File;
import javax.swing.*;

//Lee Le Xuan Part
public class LoadPanel extends JPanel {
    private JComboBox<File> filesComboBox; // Combo box for selecting files
    private JButton loadButton; // Button for loading selected file
    private LoadGameController loadGameController; // Controller for loading the game
    private Image backgroundImage; // Background image for the panel

    public LoadPanel() {
        loadGameController = new LoadGameController(this); // Initialize the controller for loading the game
        try {
            // Create a directory for files if it doesn't exist
            File files = new File("files/");
            if (!files.exists()) {
                files.mkdir();
            }
            // Get list of files from the directory
            File[] filesarr = files.listFiles();

            // Initialize JComboBox<File> with the list of files
            filesComboBox = new JComboBox<>(filesarr);

            // Set the model for the JComboBox
            filesComboBox.setModel(new DefaultComboBoxModel<>(filesarr));

            // Load the background image
            backgroundImage = new ImageIcon("images/loadPanelBackground.jpeg").getImage();

            // Use GridBagLayout to center components
            setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.insets = new Insets(10, 10, 10, 10); // Optional: Add some padding
            gbc.anchor = GridBagConstraints.CENTER;

            // Add JComboBox to the panel
            add(filesComboBox, gbc);

        } catch (Exception e) {
            // Handle exceptions
            System.out.println("An error has occurred." + e);
            System.exit(ERROR);
        }

        // Create a new GridBagConstraints for the loadButton
        GridBagConstraints loadButtonGBC = new GridBagConstraints();
        loadButtonGBC.gridx = 0;
        loadButtonGBC.gridy = 1;
        loadButtonGBC.insets = new Insets(10, 10, 10, 10); // Optional: Add some padding
        loadButtonGBC.anchor = GridBagConstraints.CENTER;

        // Create and configure the loadButton
        loadButton = new JButton("Load");
        loadButton.addActionListener(loadGameController); // Add action listener to load the game

        // Add loadButton to the panel with its own GridBagConstraints
        add(loadButton, loadButtonGBC);
    }

    // Override the paintComponent method to draw the background image
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Call the superclass method
        // Draw the background image
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }

    // Method to get the selected file from the combo box
    public File getSelectedFile() {
        if (filesComboBox != null) {
            return (File) filesComboBox.getSelectedItem();
        } else {
            return null;
        }
    }
}
