package Model;

// Law Chin Keat Part
// Point Class
public class Point extends Piece{
    public Point(){}

    public Point(int owner, String type, String filepath, int x, int y){
        super(owner, type, filepath, x, y);
    }

    // Point can only move to the front 1 or 2 steps, and by using filepath, we can know if the Point is pointing up or down
    public boolean move(int oldx, int oldy, int newx, int newy, String filepath){
        // if the Point is pointing up, it can only move upwards 1 or 2 steps
        if((filepath.contains("pointup")) && (newy-oldy == 0) && ((newx-oldx == -1) || (newx-oldx == -2))){
            return true;
        }
        // if the Point is pointing down, it can only move downwards 1 or 2 steps
        else if ((filepath.contains("pointdown")) && (newy-oldy == 0) && ((newx-oldx == 1) || (newx-oldx == 2))){
            return true;
        } 
        else return false;
    }

    // Point is not allowed to skip over any other Pieces, we do not need to check skip over if it just move 1 step
    public boolean skipOver(int oldx, int oldy, int newx, int newy, PieceButton[][] buttons){
        int z = Math.min(newx, oldx);
        // if Point moves 2 steps, we check if infront of the Point is Empty,
        // if yes == valid
        // else invalid
        if((Math.abs(newx-oldx) == 2) && (buttons[++z][oldy].getPiece() instanceof Empty == false)){
            return false;
        }
        return true;
    }
}
