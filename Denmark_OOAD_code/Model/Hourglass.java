package Model;

// Law Chin Keat Part
// Hourglass Class
public class Hourglass extends Piece{
    public Hourglass(){}

    public Hourglass(int owner, String type, String filepath, int x, int y){
        super(owner, type, filepath, x, y);
    }

    // check if the Hourglass Piece is move in a Valid move
    public boolean move(int oldx, int oldy, int newx, int newy, String filepath){
        //check is only move in a 3x2 L shape in any 4 directions
        if(((oldx-newx == 1) && (oldy-newy == 2)) || ((oldx-newx == 1) && (oldy-newy == -2)) || ((oldx-newx == -1) && (oldy-newy == 2)) || ((oldx-newx == -1) && (oldy-newy == -2))){
            return true;
        }
        //check is only move in a 2x3 L shape in any 4 directions
        else if(((oldx-newx == 2) && (oldy-newy == 1)) || ((oldx-newx == 2) && (oldy-newy == -1)) || ((oldx-newx == -2) && (oldy-newy == 1)) || ((oldx-newx == -2) && (oldy-newy == -1))){
            return true;
        }
        else return false;
    }
    
    // Hourglass Piece is allowed to skipOver any other pieces
    public boolean skipOver(int oldx, int oldy, int newx, int newy, PieceButton[][] buttons){
        return true;
    }
}
