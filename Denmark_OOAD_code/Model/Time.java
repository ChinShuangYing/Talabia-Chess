package Model;

// Law Chin Keat Part
// Time Class
public class Time extends Piece{
    public Time(){}

    public Time(int owner, String type, String filepath, int x, int y){
        super(owner, type, filepath, x, y);
    }

    public boolean move(int oldx, int oldy, int newx, int newy, String filepath){
        //check is only move diagonally
        if(Math.abs(oldx-newx) == Math.abs(oldy-newy)){
            return true;
        }
        else return false;
    }

    // Time is not allowed to skipOver any Piece, and Time can move only move diagonally in 4 directions
    public boolean skipOver(int oldx, int oldy, int newx, int newy, PieceButton[][] buttons){

        // first we need to determine the Time is move in which direction in this move, is upper-left, upper-right, lower-left or lower-right by using 2 boolean
        boolean yPos = false;
        boolean xPos = false;
        if(newy>oldy) yPos = true;
        if(newx>oldx) xPos = true;

        // after knowing the direction of the Time move, we need to check all the boxes in between the initial position and the target of the position, 
        // is there all Empty == valid or 
        // is there any other even at least one other Piece == invalid
        int z = Math.abs(newx-oldx);
        for(int i=1; i<z; i++){
            if((xPos && yPos) && (buttons[++oldx][++oldy].getPiece() instanceof Empty == false)) return false;
            else if ((!xPos && yPos) && (buttons[--oldx][++oldy].getPiece() instanceof Empty == false)) return false;
            else if ((xPos && !yPos) && (buttons[++oldx][--oldy].getPiece() instanceof Empty == false)) return false;
            else if ((!xPos && !yPos) && (buttons[--oldx][--oldy].getPiece() instanceof Empty == false)) return false;
        }        
        return true;
    }
}