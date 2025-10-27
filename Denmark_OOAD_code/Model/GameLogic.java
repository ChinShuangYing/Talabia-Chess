package Model;
import java.awt.Color;
import java.awt.Image;
import javax.swing.ImageIcon;

//Teong Zhong Ming Part

//This class handle all logic, store necessary variables
public class GameLogic {
    private static GameLogic gameLogic;                 //Singleton instance of GameLogic class
    private GameBarListener gameBarListener;
    private GamePanelListener gamePanelListener;
    private PieceButton2DArray buttonsArray;
    private PieceButton[][] buttons;
    private String filepath;
    private int oldx;
    private int oldy;
    private int turn;
    private boolean ifClicked;
    private int winner;

    //constructor will initialize PieceButton by calling the PieceButton2DArray class and get buttons from buttonsArray.
    //initialize all variables value
    private GameLogic() {
        buttonsArray = new PieceButton2DArray();
        this.buttons = buttonsArray.getButtons();
        this.oldx = -1;
        this.oldy = -1;
        this.turn = 0;
        this.ifClicked = false;
    }

    //gobal entry point for get the instance of GameLogic
    public static GameLogic getLogic() {
        if (gameLogic == null) {
            gameLogic = new GameLogic();
        }
        return gameLogic;
    }

    //Remove instance of Gamelogic
    public static void removeLogic() {
        gameLogic = null;
    }

    //Attach GameBarListener to GameLogic
    public void addGameBarObserver(GameBarListener gameBarListener) {
        this.gameBarListener = gameBarListener;
    }

    //Attach GamepanelListener to GameLogic
    public void addGamePanelObserver(GamePanelListener gamePanelListener) {
        this.gamePanelListener = gamePanelListener;
    }

    //Getter and setter function for 'IfClicked'
    public boolean getIfClicked(){ return ifClicked;}
    public void setIfClicked(boolean ifClicked){this.ifClicked = ifClicked;}

    //Getter function for 'Oldx' and 'OldY'
    public int getOldX() {return oldx;}
    public int getOldY() {return oldy;}

    //OverLoading method for setter function for 'OldX' and 'OldY'
    public void setOldX(int x) { oldx = x;}
    public void setOldY(int y) { oldy = y;}

    //Getter and setter function for 'filepath'
    public String getFilePath() {return filepath;}
    public void setFilePath(String filepath) {this.filepath = filepath;}

    //Getter and setter function for 'turn'
    public int getTurn(){return turn;}
    public void setTurn(int turn) {
        this.turn = turn;
        gameBarListener.onTurnUpdate();   //notify observer to update the turn in GameBar
    }

    //Getter and setter function for 'buttons'
    public PieceButton[][] getButtons(){return buttons;}
    public void setButtons(PieceButton[][] buttons){this.buttons = buttons;}
    
    //This function handle changing the icon of button when it meets the condition
    //1. If button owner is 1(yellow) and button x position(row) is 0 change it's image to yellow_pointdown
    //2. If button owner is 1(yellow) and button x position(row) is 5 change it's image to yellow_pointup
    //3. If button owner is 2(blue) and button x position(row) is 0 change it's image to blue_pointdown
    //4. If button owner is 2(blue) and button x position(row) is 5 change it's image to blue_pointup
    public void flipPointPiece(PieceButton button, int newx) {
        if (button.getPiece().getOwner() == 1 && newx == 0) {
            button.getPiece().setFilePath("images/yellow_pointdown.png");
        } 
        else if (button.getPiece().getOwner() == 2 && newx == 0){
            button.getPiece().setFilePath("images/blue_pointdown.png");
        }
        else if (button.getPiece().getOwner() == 1 && newx == 5){
            button.getPiece().setFilePath("images/yellow_pointup.png");
        }
        else if (button.getPiece().getOwner() == 2 && newx == 5){
            button.getPiece().setFilePath("images/blue_pointup.png");
        }
        Image image = new ImageIcon(button.getPiece().getFilePath()).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        gamePanelListener.onSetIcon(button,image); // notify observer
        gamePanelListener.onRepaint(button); // notify observer
    }

    public void setJButtonBoard(int oldx, int oldy, int newx, int newy) {
        // Set the destination button with the source piece
        buttons[newx][newy].setPiece(buttons[oldx][oldy].getPiece());
        buttons[newx][newy].getPiece().setX(newx);
        buttons[newx][newy].getPiece().setY(newy);
    
        // Set the source button with an empty piece
        buttons[oldx][oldy].setPiece(new Empty(0, "Empty", null, oldx, oldy));
    }

    public void updateGUI(int oldx, int oldy, int newx, int newy){
        // call setButtonIcon function to update the icons for both buttons
        setButtonIcon(newx, newy);
        setButtonIcon(oldx, oldy);
        buttons[oldx][oldy].setBackground(Color.WHITE);
    
        // Repaint the buttons and the panel
        gamePanelListener.onRepaint(oldx,oldy); // notify observer
        gamePanelListener.onRepaint(newx,newy); // notify observer
    }

    //set Button icon depend on its filepath
    public void setButtonIcon(int i, int j){
        if (buttons[i][j].getPiece().getFilePath() != null) {
            buttons[i][j].setIcon(new ImageIcon(new ImageIcon(buttons[i][j].getPiece().getFilePath()).getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH)));
        }
        else buttons[i][j].setIcon(null);
    }

    //Loop through all array to find the type of the piece (Time and Plus)
    //1. if Piece Type is 'Time' and its owner is 1, recreate its piece to 'Plus' with owner 1
    //2. if Piece Type is 'Time' and its owner is 2, recreate its piece to 'Plus' with owner 2
    //3. if Piece Type is 'Plus' and its owner is 1, recreate its piece to 'Time' with owner 1
    //4. if Piece Type is 'Plus' and its owner is 2, recreate its piece to 'Time' with owner 2
    public void switchTimePlus() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                if (buttons[i][j].getPiece().getType() == "Time" && buttons[i][j].getPiece().getOwner() == 1){
                    buttons[i][j].setPiece(new Plus(buttons[i][j].getPiece().getOwner(), "Plus", "images/yellow_plus.png", buttons[i][j].getPiece().getX(), buttons[i][j].getPiece().getY()));
                }
                else if (buttons[i][j].getPiece().getType() == "Time" && buttons[i][j].getPiece().getOwner() == 2){
                    buttons[i][j].setPiece(new Plus(buttons[i][j].getPiece().getOwner(), "Plus", "images/blue_plus.png", buttons[i][j].getPiece().getX(), buttons[i][j].getPiece().getY()));
                }
                else if (buttons[i][j].getPiece().getType() == "Plus" && buttons[i][j].getPiece().getOwner() == 1){
                    buttons[i][j].setPiece(new Time(buttons[i][j].getPiece().getOwner(), "Time", "images/yellow_time.png", buttons[i][j].getPiece().getX(), buttons[i][j].getPiece().getY()));
                }
                else if (buttons[i][j].getPiece().getType() == "Plus" && buttons[i][j].getPiece().getOwner() == 2){
                    buttons[i][j].setPiece(new Time(buttons[i][j].getPiece().getOwner(), "Time", "images/blue_time.png", buttons[i][j].getPiece().getX(), buttons[i][j].getPiece().getY()));
                }
                setButtonIcon(i,j);
                gamePanelListener.onRepaint(i,j); // notify observer
            }
        }
    }

    //check if picking own Piece - 0(null), 1(player1), 2(player2)
    //1. if owner = 1 and 1%2=1 not equal to 0%2=2 indicate picking own piece -- return true
    //2. if owner = 2 and 2%2=0 is equal to 0%2=0 indicate picking other player piece -- return false
    public boolean ifPickedOwn(int oldx, int oldy){
        if((buttons[oldx][oldy].getPiece().getOwner() != 0) && (buttons[oldx][oldy].getPiece().getOwner()%2 != turn%2)){
            return true;
        }
        return false;
    }

    //if owner of the destination piece is not equal to my picking piece, indicating destination piece is not mine and can be captured
    //else indicating destination piece is my piece also, cannot be captured
    public boolean ifNotEatOwnChess(int oldx, int oldy, int newx, int newy){
        if((buttons[newx][newy].getPiece().getOwner())!=(buttons[oldx][oldy].getPiece().getOwner())){
            return true;
        }
        return false;
    }

    //checking each type of piece for its rules of moving the piece and the rules of skipOver, if both return true so the piece can be move
    public boolean ifValidMove(int oldx, int oldy, int newx, int newy){
        if((buttons[oldx][oldy].getPiece()).move(oldx, oldy, newx, newy, filepath) && (buttons[oldx][oldy].getPiece()).skipOver(oldx, oldy, newx, newy, buttons)){
            return true;
        }
        return false;
    }

    //loop through all buttons array to check currently picking piece its valid move,skipOver and owner, if all true, changes that button color to green
    public void showAllPossibleMove(){
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                if((buttons[oldx][oldy].getPiece()).move(oldx, oldy, i, j, filepath) && (buttons[oldx][oldy].getPiece()).skipOver(oldx, oldy, i, j, buttons) && ((buttons[i][j].getPiece().getOwner())!=(buttons[oldx][oldy].getPiece().getOwner()))){
                    gamePanelListener.onSetGreenBackground(i, j); // notify observer
                }
            }
        }
    }

    //set all button's background to white
    public void removeAllPossibleMove(){
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                gamePanelListener.onSetWhiteBackground(i,j); // notify observer
            }
        }
    }

    //checking button array to find 'Sun' type of piece, if count == 2, which indicate got two 'sun' in button array so no one win,
    //if count == 1, only one 'sun' in button array, will get its owner, and that owner win.
    public boolean isGameEnd(){
        winner = 0;
        int count = 0;
        for(int i=0; i<6; i++){
            for(int j=0; j<7; j++){
                if(buttons[i][j].getPiece() instanceof Sun){
                    winner = buttons[i][j].getPiece().getOwner();
                    count++;
                }
                if(count==2) return false;
            }
        }
        return true;
    }

    //showing game end message
    public String showGameEnd(){
        String message = "Player " + ((winner == 1) ? "Yellow" : "Blue") + " wins!";
        return message;
    }

    //disable all buttons, cannot be press
    public void disableAllButtons() {
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                gamePanelListener.onSetEnabled(i, j);
            }
        }
        gameBarListener.onGameEnd(); // notify observer
    }

    
    public void flipBoard(PieceButton[][] buttons){
        gamePanelListener.onPanelRemove(); //notify observer to remove all component in GamePanel
        PieceButton[][] tempButtons = new PieceButton[6][7];

        //loop through buttons array, set 'Point' piece image filepath from yellow_up to yellow_down and so on
        for(int i=0; i<6; i++){
            for(int j=0; j<7; j++){
                if ("images/yellow_pointup.png".equals(buttons[5-i][6-j].getPiece().getFilePath())) {
                    buttons[5-i][6-j].getPiece().setFilePath("images/yellow_pointdown.png");
                } else if ("images/yellow_pointdown.png".equals(buttons[5-i][6-j].getPiece().getFilePath())) {
                    buttons[5-i][6-j].getPiece().setFilePath("images/yellow_pointup.png");
                } else if ("images/blue_pointup.png".equals(buttons[5-i][6-j].getPiece().getFilePath())) {
                    buttons[5-i][6-j].getPiece().setFilePath("images/blue_pointdown.png");
                } else if ("images/blue_pointdown.png".equals(buttons[5-i][6-j].getPiece().getFilePath())) {
                    buttons[5-i][6-j].getPiece().setFilePath("images/blue_pointup.png");
                }
                
                //rotate PieceButton 180 degree
                buttons[i][j].getPiece().setX(5-i);
                buttons[i][j].getPiece().setY(6-j);

                gamePanelListener.onButtonRemove(i, j); //notify observer to remove old button

                //adding rotated buttons to tempButtons arrays
                tempButtons[i][j] = buttons[5-i][6-j];
            }
        }

        //set buttons to rotated buttons 'tempButtons'
        this.buttons = tempButtons;
        gamePanelListener.onInitiateFlippedBoard(this.buttons); //notify observer to flipboard
    }
}
