package Controller;
import Model.*;
import View.*;
import java.awt.event.MouseListener;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.event.MouseEvent;

// Jackter Un Chia Te part
// Handle mouseListener in GamePanel
public class GamePanelController implements MouseListener{
    private GamePanel gamePanel;
    private GameLogic gameLogic;
    private PieceButton[][] buttons;

    //Initialise the controller with gamePanel and gameLogic
    public GamePanelController(GamePanel gamePanel, GameLogic gameLogic) {
        this.gamePanel = gamePanel;
        this.gameLogic = gameLogic;
        this.buttons = gameLogic.getButtons();
    }
    
    // If mouse click (Handle mouse clicked event)
    @Override
    public void mouseClicked(MouseEvent e) {
        //Get the clicked button
        PieceButton button = (PieceButton)e.getSource();

        // When the game ended, all the button is set to unclickable
        if (!button.isEnabled()) {
            return;
        }
       
        //If no button is clicked before and now a button is clicked
        if(!gameLogic.getIfClicked()){
            this.buttons = gameLogic.getButtons();

            //Check if the clicked piece is belongs to the current player, if yes, save the current clicked piece data
            if(gameLogic.ifPickedOwn(button.getPiece().getX(), button.getPiece().getY())){
                button.setBackground(new Color(157, 242, 250));
                gameLogic.setOldX(button.getPiece().getX());
                gameLogic.setOldY(button.getPiece().getY());
                gameLogic.setFilePath(button.getPiece().getFilePath());

                //and set IfClicked to true
                gameLogic.setIfClicked(true); // so that we know a piece is chose now and the next clicked will be the destination of the move of this piece
                gameLogic.showAllPossibleMove(); // show all the valid possible move of this selected piece in by setting the background of the valid move to green color
            }
            else;
        }

        // we know that when IfClicked is true, the next clicked is the destination move of the previous selected piece
        else{
            //If the button being clicked in this round is the same as the button clicked in the previous clicked, meaning that player want to cancel the clicked and want to choose another piece
            if(button.getPiece().getX() == gameLogic.getOldX() && button.getPiece().getY() == gameLogic.getOldY()){
                button.setBackground(Color.WHITE);          
                gameLogic.setIfClicked(false); // set IfClicked back to false      
                gameLogic.setOldX(-1);          
                gameLogic.setOldY(-1);
                gameLogic.removeAllPossibleMove(); // Remove all possible move of green color
            }

            //the button clicked this round is not same as the previous round, and now we want to check if this move valid
            else{
                int oldx = gameLogic.getOldX();
                int oldy = gameLogic.getOldY();
                int turn = gameLogic.getTurn();

                // Check if the destination of this move is capturing or eating own piece, if yes, it is an invalid move
                // Check if the selected piece in the previous round is following its valid move, "!!Note that every piece has their own rules while checking valid move!!"
                if((gameLogic.ifNotEatOwnChess(oldx, oldy, button.getPiece().getX(), button.getPiece().getY())) && gameLogic.ifValidMove(oldx, oldy, button.getPiece().getX(), button.getPiece().getY())){

                    // Check if the selected piece in the previous round is Point and if it hits the end of the board either top or bottom, if yes then flip the Piece by changing its direction from up to down or down to up
                    if(buttons[oldx][oldy].getPiece() instanceof Point && (button.getPiece().getX() == 0 || button.getPiece().getX() == 5)){
                        gameLogic.flipPointPiece(buttons[oldx][oldy], button.getPiece().getX());
                    }

                    // Update the board and turn
                    gameLogic.setJButtonBoard(oldx, oldy, button.getPiece().getX(), button.getPiece().getY());
                    gameLogic.updateGUI(oldx, oldy, button.getPiece().getX(), button.getPiece().getY());
                    turn++;
                    gameLogic.setTurn(turn);
                    
                    // Remove all possible move and clear the selection
                    gameLogic.removeAllPossibleMove();
                    gameLogic.setOldX(-1);          
                    gameLogic.setOldY(-1);

                    // Check if game is end
                    if(gameLogic.isGameEnd()){
                        String message = gameLogic.showGameEnd();
                        JOptionPane.showMessageDialog(gamePanel, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);
                        gameLogic.disableAllButtons();
                    }
                    
                    // Set ifClicked to false
                    gameLogic.setIfClicked(false);

                    // Change the time chess to plus chess, plus chess to time chess every 4 turn
                    if(turn%4==0){
                        gameLogic.switchTimePlus();
                    }
                    
                    // Flip the entire board 180 degree, and it's indicating the opponent player turn
                    gameLogic.flipBoard(this.buttons);
                }
            }   
        }
    }

    @Override
    public void mousePressed(MouseEvent e){

    }

    @Override
    public void mouseReleased(MouseEvent e){

    }

    //If mouse enter a button
    @Override
    public void mouseEntered(MouseEvent e) {
        // NOTE!!!

        // if getIfClick is false:
        // 1. light blue: own piece, clickable
        // 2. red: opponent piece or empty piece, unclickable

        // if getIfClick is true:
        // 1. light blue: selected piece
        // 2. red: invalid move
        // 3. green: valid move

        PieceButton button = (PieceButton) e.getSource();
        int oldx = gameLogic.getOldX();
        int oldy = gameLogic.getOldY();
        String filepath = gameLogic.getFilePath();

        // When the game ended, all the button is set to unclickable
        if (!button.isEnabled()) {
            return;
        }
        //If no chess piece is selected and entered chess piece is belong to current player, the background of that piece button will set to light blue color
        if (!gameLogic.getIfClicked() && gameLogic.ifPickedOwn(button.getPiece().getX(), button.getPiece().getY())) {
            button.setBackground(new Color(157, 242, 250));
        }
        //If own chess piece is selected and enter the valid move
        else if(gameLogic.getIfClicked() && (buttons[oldx][oldy].getPiece()).move(oldx, oldy, button.getPiece().getX(), button.getPiece().getY(), filepath) && (button.getPiece().getOwner()!=buttons[oldx][oldy].getPiece().getOwner()) && (buttons[oldx][oldy].getPiece()).skipOver(oldx, oldy, button.getPiece().getX(), button.getPiece().getY(), buttons)){
            button.setBackground(Color.GREEN);
        }
        //If entered the selected piece
        else if(button.getPiece().getX() == oldx && button.getPiece().getY() == oldy){
            button.setBackground(new Color(157, 242, 250));
        }
        //Other invalid movement set to red 
        else {
            button.setBackground(new Color(237, 59, 98));
        }
    }

    //If mouse exited a button
    @Override
    public void mouseExited(MouseEvent e) {
        PieceButton button = (PieceButton) e.getSource();
        int oldx = gameLogic.getOldX();
        int oldy = gameLogic.getOldY();
        String filepath = gameLogic.getFilePath();
        
        //If mouse exit from any chess piece and it is not the selected piece, reset the background to white color
        if (button.getPiece().getX() != oldx || button.getPiece().getY() != oldy) {
            button.setBackground(Color.WHITE);
        }
        
        //If selected a own piece and exit the valid move is green
        //If opponent chess pieces inside the valid move also show green means can eat the chess
        if(gameLogic.getIfClicked() && (buttons[oldx][oldy].getPiece()).move(oldx, oldy, button.getPiece().getX(), button.getPiece().getY(), filepath) && (buttons[oldx][oldy].getPiece()).skipOver(oldx, oldy, button.getPiece().getX(), button.getPiece().getY(), buttons) && ((button.getPiece().getOwner())!=(buttons[oldx][oldy].getPiece().getOwner()))){
            button.setBackground(Color.GREEN);
        }

        //If mouse exit from the selected piece, it remain it as light blue
        if (button.getPiece().getX() == oldx && button.getPiece().getY() == oldy) {
            button.setBackground(new Color(157, 242, 250));
        }
    }
}
