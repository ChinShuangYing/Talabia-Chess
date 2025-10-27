package Controller;
import View.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

//Chin Shuang Ying part
//take action on the "Load Game" button in the main panel
public class LoadPanelController implements ActionListener,WindowListener{
    private MainPanel mainPanel;

    public LoadPanelController(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
    }

    //will be triggered when the "Load Game" button is clicked in the main panel
    @Override
    public void actionPerformed(ActionEvent evt) {
        //open a new "Load Game" window
        JFrame pFrame = new JFrame("Load Game");        
        pFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //add the window listener to the "Load Game" window
        pFrame.addWindowListener(this);         

        //create LoadPanel and add into the "Load Game" window
        LoadPanel panel = new LoadPanel();
        pFrame.getContentPane().add(panel);
        pFrame.setSize(500, 450);
        pFrame.setVisible(true);
    }
    
    //Hide main panel window if it show the load panel window is opened
    public void windowOpened(WindowEvent e) {
        SwingUtilities.getWindowAncestor(mainPanel).setVisible(false);
    }

    public void windowClosing(WindowEvent e) {
    }

    //show main panel window if it show the load panel window is closed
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

