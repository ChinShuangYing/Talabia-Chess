package Model;

// Law Chin Keat Part
// Empty class is used for the empty space on the board, instead of using null to represent our empty space on the game board, we create an object Empty for them
public class Empty extends Piece{
    public Empty(){}

    public Empty(int owner, String type, String filepath, int x, int y){
        super(owner, type, filepath, x, y);
    }

    // while checking move for empty Piece, it always return false and never able to choose it
    public boolean move(int oldx, int oldy, int newx, int newy, String filepath){
        return false;
    }

    // while checking skipOver for empty Piece, it always return false and never able to choose it
    public boolean skipOver(int oldx, int oldy, int newx, int newy, PieceButton[][] buttons){
        return false;
    }
}
