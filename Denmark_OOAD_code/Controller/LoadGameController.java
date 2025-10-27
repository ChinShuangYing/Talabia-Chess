package Controller;
import View.*;
import Model.*;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.File;
import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;


// Jackter Un Chia Te part
// Take action when user click on the 'LOAD' button
public class LoadGameController implements ActionListener,WindowListener {
    private LoadPanel loadPanel;
    private GameLogic gameLogic;
    private String fileName;


    //Remove the existing GameLogic --> null, and get a new GameLogic from load file
    public LoadGameController(LoadPanel loadPanel) {
        GameLogic.removeLogic();
        this.gameLogic = GameLogic.getLogic();
        this.loadPanel = loadPanel;
    }

    // Will be triggered when 'Load' button is clicked
    @Override
    public void actionPerformed(ActionEvent evt) {
        // Create a temporary 2d array
        PieceButton[][] tempButtons = new PieceButton[6][7];
        
        // Get the selected file from the load panel
        try {
            File selectedFile = loadPanel.getSelectedFile();
            // Get the file name
            fileName = selectedFile.getName();
            //Reading the file and parsing the needed variable in the file
            Scanner reader = new Scanner(selectedFile);
            int owner;
            String type;
            String filePath;
            int x;
            int y;
            int turn;

            for (int i = 0; i < 6; i++) {
                for (int j = 0; j < 7; j++) {
                    // Initialize the PieceButton before setting the piece
                    tempButtons[i][j] = new PieceButton();

                    //Read piece object information and create object to pass to it
                    owner = reader.nextInt();
                    type = reader.next();
                    filePath = reader.next();
                    x = reader.nextInt();
                    y = reader.nextInt();

                    if (type.equals("Plus")) tempButtons[i][j].setPiece(new Plus(owner, type, filePath, x, y));
                    else if (type.equals("Hourglass")) tempButtons[i][j].setPiece(new Hourglass(owner, type, filePath, x, y));
                    else if (type.equals("Time")) tempButtons[i][j].setPiece(new Time(owner, type, filePath, x, y));
                    else if (type.equals("Sun")) tempButtons[i][j].setPiece(new Sun(owner, type, filePath, x, y));
                    else if (type.equals("Empty")) tempButtons[i][j].setPiece(new Empty(owner, type, filePath, x, y));
                    else if (type.equals("Point")) tempButtons[i][j].setPiece(new Point(owner, type, filePath, x, y));

                }
            }

            //Create a new JFrame to display the loaded game 
            JFrame pFrame = new JFrame(fileName);
            pFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            pFrame.addWindowListener(this);
            pFrame.setLayout(new BorderLayout());

            //Set the temporary buttons to the gamelogic buttons
            gameLogic.setButtons(tempButtons);

            // Create a new GamePanel and GameBar with the updated GameLogic
            GamePanel panel2 = new GamePanel(gameLogic);
            GameBar panel1 = new GameBar(gameLogic, fileName, pFrame);

            //Read and pass the turn information from loaded file and set it into the GameLogic
            turn = reader.nextInt();
            gameLogic.setTurn(turn);

            //Close the file reader
            reader.close();
            
            //Add the GameBar on top and the GamePanel to the center of the JFrame  
            //Set the size of JFrame and make it visible
            pFrame.getContentPane().add(panel1, BorderLayout.NORTH);
            pFrame.getContentPane().add(panel2, BorderLayout.CENTER);
            pFrame.setSize(500, 450);
            pFrame.setVisible(true);

        } catch (Exception e) {
            //Print any exceptions if occured during the loading process
            e.printStackTrace();
        }
    }
    
    //Hide loadpanel window if it show the loaded game window is opened
    public void windowOpened(WindowEvent e) {
        SwingUtilities.getWindowAncestor(loadPanel).setVisible(false);
    }

    public void windowClosing(WindowEvent e) {
    }

    //show loadpanel window if it show the loaded game window is closed
    public void windowClosed(WindowEvent e) {
        SwingUtilities.getWindowAncestor(loadPanel).setVisible(true);
    }

    public void windowIconified(WindowEvent e) {
    }

    public void windowDeiconified(WindowEvent e) {
    }

    public void windowActivated(WindowEvent e) {
    }

    public void windowDeactivated(WindowEvent e) {
    }
}
