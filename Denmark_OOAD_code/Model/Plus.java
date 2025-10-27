package Model;

// Law Chin Keat Part
// Plus Class
public class Plus extends Piece{
    public Plus(){}

    public Plus(int owner, String type, String filepath, int x, int y){
        super(owner, type, filepath, x, y);
    }

    public boolean move(int oldx, int oldy, int newx, int newy, String filepath){
        // check is only move vertically
        if((oldx-newx != 0) && (oldy-newy == 0)){
            return true;
        }
        // check is only move horizontally
        else if((oldy-newy != 0) && (oldx-newx == 0)){
            return true;
        }
        else return false;
    }

    // Plus is not allowed to skipOver any Piece, and Plus can move vertically to up and down as well as horizontally left and right
    public boolean skipOver(int oldx, int oldy, int newx, int newy, PieceButton[][] buttons){

        // first we need to determine the Plus is move in which direction in this move, is up, down, left or right by using 2 boolean
        boolean isVertical = false;
        boolean isLeftorUp = false;
        if(newy-oldy == 0) isVertical = true;
        if(oldx>=newx && oldy>=newy) isLeftorUp = true;

        // after knowing the direction of the Plus move, we need to check all the boxes in between the initial position and the target of the position, 
        // is there all Empty == valid or 
        // is there any other even at least one other Piece == invalid
        int count = Math.max(Math.abs(newx-oldx), Math.abs(newy-oldy));
        for(int i=1; i<count; i++){
            if((isVertical && isLeftorUp) && (buttons[--oldx][oldy].getPiece() instanceof Empty == false)) return false;
            else if((!isVertical && isLeftorUp) && (buttons[oldx][--oldy].getPiece() instanceof Empty == false)) return false;
            else if((isVertical && !isLeftorUp) && (buttons[++oldx][oldy].getPiece() instanceof Empty == false)) return false;
            else if((!isVertical && !isLeftorUp) && (buttons[oldx][++oldy].getPiece() instanceof Empty == false)) return false;
        }
        return true;
    }
}
