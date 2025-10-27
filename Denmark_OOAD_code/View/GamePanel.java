package View;
import Model.*;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import Controller.GamePanelController;
import java.awt.*;

// Lee Le Xuan Part
// This class represents the game panel where the game board is displayed.
public class GamePanel extends JPanel implements GamePanelListener{
    private GameLogic gameLogic;
    private PieceButton[][] buttons;
    
    // Initializes the game logic and sets up the UI components
    public GamePanel(GameLogic gameLogic) {
        this.gameLogic = gameLogic;
        this.buttons = gameLogic.getButtons(); // Retrieve the game buttons from the game logic
        gameLogic.addGamePanelObserver(this); // Register this panel as an observer to the game logic
        this.setLayout(new GridLayout(6, 7)); // Set the layout of the panel as a 6x7 grid

        initiateBoard(); // Initialize the game board
    }

    // Method to initialize the game board
    private void initiateBoard() {
        GamePanelController gamePanelController = new GamePanelController(this, gameLogic); // Create controller for game buttons
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                buttons[i][j].setBackground(Color.WHITE); // Set background color of buttons to white
                buttons[i][j].addMouseListener(gamePanelController); // Add mouse listener to handle button clicks
                if (buttons[i][j].getPiece().getFilePath() != null) {
                    // Set icon for buttons if piece image file path is available
                    buttons[i][j].setIcon(new ImageIcon(new ImageIcon(buttons[i][j].getPiece().getFilePath()).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)));
                }
                this.add(buttons[i][j]); // Add button to the panel
            }
        }
    }

    // Method called when a panel needs to be removed
    @Override
    public void onPanelRemove() {
        this.removeAll(); // Remove all components from the panel
    }

    // Method called when a button needs to be removed from the panel
    @Override
    public void onButtonRemove(int i, int j) {
        this.remove(buttons[i][j]); // Remove specified button from the panel
    }

    // This method is called when initiating a flipped board
    // It updates the UI to reflect the flipped board state.
    @Override
    public void onInitiateFlippedBoard(PieceButton[][] buttons) {
        for (int i = 0; i < 6; i++) {      // Loop through the rows of the board
            for (int j = 0; j < 7; j++) {     // Loop through the columns of the board
                buttons[i][j].setBackground(Color.WHITE);  // Set the background color of the button to white

                // Check if the piece associated with the button has a file path for its image
                if (buttons[i][j].getPiece().getFilePath() != null) {   
                    // If a file path is available, set the icon of the button with the image
                    buttons[i][j].setIcon(new ImageIcon(new ImageIcon(buttons[i][j].getPiece().getFilePath()).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)));
                }
                this.add(buttons[i][j]);
            }
        }
    }

    // Method called when a button's background needs to be Green
    @Override
    public void onSetGreenBackground(int i, int j) {
        this.buttons = gameLogic.getButtons();
        buttons[i][j].setBackground(Color.GREEN);
    }

    // Method called when a button's background needs to be White
    @Override
    public void onSetWhiteBackground(int i, int j) {
        this.buttons = gameLogic.getButtons();
        buttons[i][j].setBackground(Color.WHITE);
    }

    // Method called when need to set buttons icon
    @Override
    public void onSetIcon(PieceButton button, Image image) {
        button.setIcon(new ImageIcon(image));
    }

    // Method called when a button's need to be repaint
    @Override
    public void onRepaint(PieceButton button) {
       button.repaint();
    }

    // Method called when a button's need to be repaint
    @Override
    public void onRepaint(int i, int j) {
        this.buttons = gameLogic.getButtons();
        buttons[i][j].repaint();
    }

    // Method called when a button's need to be disable
    @Override
    public void onSetEnabled(int i, int j) {
        this.buttons = gameLogic.getButtons();
        buttons[i][j].setEnabled(false);
    }
}





