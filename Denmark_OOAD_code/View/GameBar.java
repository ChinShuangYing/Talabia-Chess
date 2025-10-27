package View;
import Model.*;
import java.awt.*;
import javax.swing.*;
import Controller.SaveGameController;

// Lee Le Xuan part
// This class represents the game bar panel displayed in the user interface.
public class GameBar extends JPanel implements GameBarListener {
    PieceButton2DArray pieceButton2DArray; 
    private SaveGameController saveGameController; // Controller for saving the game
    private GameLogic gameLogic; // Reference to the game logic
    private JLabel turnPlayerLabel; // Label to display the current turn
    private JButton saveButton; // Button to save the game

    // Initializes the game logic and sets up the UI components
    public GameBar(GameLogic gameLogic, String filename, JFrame pFrame) {
        this.gameLogic = gameLogic;
        saveGameController = new SaveGameController(this, gameLogic, filename, pFrame); // Instantiate the save game controller

        gameLogic.addGameBarObserver(this); // Register this panel as an observer to the game logic
        this.setLayout(new BorderLayout()); // Set the layout of the panel as BorderLayout

        turnPlayerLabel = new JLabel("Turn: " + Integer.toString(gameLogic.getTurn())); // Create turn label with initial value

        saveButton = new JButton("Save"); // Create save button
        saveButton.addActionListener(saveGameController); // Add action listener to the save button

        add(turnPlayerLabel, BorderLayout.WEST); // Add turn label to the left side of the panel
        add(saveButton, BorderLayout.EAST); // Add save button to the right side of the panel
    }

    // Method called when the turn updates in the game logic
    @Override
    public void onTurnUpdate() {
        turnPlayerLabel.setText("Turn: " + Integer.toString(gameLogic.getTurn())); // Update turn label with current turn number
    }

    // Method called when the game ends
    @Override
    public void onGameEnd() {
        saveButton.setEnabled(false); // Disable the save button when the game ends
    }

    // Method to exit the game
    public void gameExit() {
        System.exit(ERROR);
    }
}
