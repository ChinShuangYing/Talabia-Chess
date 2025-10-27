package Controller;
import View.*;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import Model.GameLogic;

//Chin Shuang Ying part
//take action on the "New Game" button in the main panel
public class NewGameController implements ActionListener,WindowListener{
    private MainPanel mainPanel;
    private GameLogic gameLogic;

    //will be triggered when the "New Game" button in the main panel is clicked
    @Override
    public void actionPerformed(ActionEvent evt) {
        //remove the existing GameLogic --> null, and get a new GameLogic
        GameLogic.removeLogic();
        gameLogic = GameLogic.getLogic();
        //create a new "New Game" window
        JFrame pFrame = new JFrame("New Game");
        pFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //add the window listener to the "New Game" window
        pFrame.addWindowListener(this);
        pFrame.setLayout(new BorderLayout());

        //create new game panel and game bar with the new GameLogic 
        GamePanel panel2 = new GamePanel(gameLogic);
        GameBar panel1 = new GameBar(gameLogic, "", pFrame);

        //add the new game panel and game bar into the "New Game" window
        pFrame.getContentPane().add(panel1, BorderLayout.NORTH);
        pFrame.getContentPane().add(panel2, BorderLayout.CENTER);
        pFrame.setSize(500, 450);
        pFrame.setVisible(true); 
    }
    
    public NewGameController(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
    }

    //Hide main panel window if it show the new game window is opened
    public void windowOpened(WindowEvent e) {
        SwingUtilities.getWindowAncestor(mainPanel).setVisible(false);
    }

    public void windowClosing(WindowEvent e) {
    }

     //show main panel window if it show the new game window is closed
    public void windowClosed(WindowEvent e) {
        SwingUtilities.getWindowAncestor(mainPanel).setVisible(true);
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

