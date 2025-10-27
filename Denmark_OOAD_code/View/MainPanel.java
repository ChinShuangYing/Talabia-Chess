package View;
import Controller.*;
import java.awt.*;
import javax.swing.*;

//Lee Le Xuan Part
public class MainPanel extends JPanel {
    private JLabel title; // Label for displaying the game title
    private JButton newGame; // Button to start a new game
    private JButton loadGame; // Button to load a saved game
    private Image backgroundImage; // New field for the background image

    // Constructor for the MainPanel
    public MainPanel() {
        backgroundImage = new ImageIcon("images/background.jpeg").getImage(); // Load the background image
        this.setLayout(new GridBagLayout()); // Set layout to GridBagLayout for flexible component positioning
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10); // Optional: Add some padding

        // Create and configure the title label
        title = new JLabel("TALABIA CHESS GAME");
        title.setForeground(Color.WHITE); // Set text color
        title.setFont(new Font("Cooper Black", Font.BOLD, 30)); // Set font and style
        title.setPreferredSize(new Dimension(500, 80)); // Set preferred size

        // Add the title label to the panel
        gbc.anchor = GridBagConstraints.CENTER;
        this.add(title, gbc);

        // Create and configure the new game button
        newGame = new JButton("New Game");
        newGame.addActionListener(new NewGameController(this)); // Add action listener for new game
        newGame.setForeground(new Color(84, 50, 8)); // Set text color
        newGame.setBackground(new Color(234, 182, 118)); // Set background color
        newGame.setFont(new Font("Cooper Black", Font.PLAIN, 20)); // Set font and style

        // Add the new game button to the panel
        gbc.gridy = 1;
        this.add(newGame, gbc);

        // Create and configure the load game button
        loadGame = new JButton("Load Game");
        loadGame.addActionListener(new LoadPanelController(this)); // Add action listener for load game
        loadGame.setForeground(new Color(84, 50, 8)); // Set text color
        loadGame.setBackground(new Color(234, 182, 118)); // Set background color
        loadGame.setFont(new Font("Cooper Black", Font.PLAIN, 20)); // Set font and style

        // Add the load game button to the panel
        gbc.gridy = 2;
        this.add(loadGame, gbc);
    }

    // Override the paintComponent method to draw the background image
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Call the superclass method
        // Draw the background image
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
    }
}
