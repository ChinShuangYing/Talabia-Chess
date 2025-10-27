package Controller;
import View.*;
import Model.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

// Jackter Un Chia Te part
// Take action when user click on the 'SAVE' button
public class SaveGameController implements ActionListener{

    private GameBar gameBar;
    private GameLogic gameLogic;
    private String filename = "";
    private JFrame pFrame;

    // Variable that need to be used in this controller
    public SaveGameController(GameBar gameBar, GameLogic gameLogic, String filename, JFrame pFrame) {
        this.gameBar = gameBar;
        this.gameLogic = gameLogic;
        this.filename = filename;
        this.pFrame = pFrame;
    }

    // Will be triggered when 'Save' button is clicked
    @Override
    public void actionPerformed(ActionEvent evt) {
        // Pop out a window to let user save and naming the file
        String fileName = "";
        while (fileName.equals("")) {
            // If it is a saved file, the dialog will pre showing the saved file name, easier for user to implement to save a saved file
            fileName = JOptionPane.showInputDialog("Enter the file name", filename);
            // User is not allowed to save with a empty or null file name
            if (fileName.equals("") || fileName == null) {
                JOptionPane.showMessageDialog(null, "Please input a valid file name");
            } else {
            // It is a valid file name and break from the while loop
                break;
            }
        }
    
        try {
            // Store the file into the directory of files
            File files = new File("files/");
            // Create directory 'files' if it doesnt exist
            if (!files.exists()) {
                files.mkdir();
            }
            // Write the game data into the saved file
            FileWriter writer = new FileWriter("files/" + fileName);
            // Saving all the datas or attributes of every Pieces on the board in type of String, so that it is human-readable in txt file
            for (int i = 0; i < 6; i++) {
                for (int j = 0; j < 7; j++) {
                    writer.write(String.valueOf(gameLogic.getButtons()[i][j].getPiece().getOwner()) + " ");
                    writer.write(gameLogic.getButtons()[i][j].getPiece().getType() + " ");
                    writer.write(gameLogic.getButtons()[i][j].getPiece().getFilePath() + " ");
                    writer.write(String.valueOf(gameLogic.getButtons()[i][j].getPiece().getX()) + " ");
                    writer.write(String.valueOf(gameLogic.getButtons()[i][j].getPiece().getY()) + "\n");
                }
            }
            // Save the current turn of the file
            writer.write(String.valueOf(gameLogic.getTurn()));
            // Dispose the gamePanel and gameBar
            pFrame.setTitle(fileName);
            filename = fileName;
            writer.close();

        // Handle the exception by print ("Error") and calling the gameexit() method from gamebar to exit  
        } catch (Exception e) {
            System.out.println("Error");
            e.printStackTrace();
            gameBar.gameExit();
        }
    }
}
