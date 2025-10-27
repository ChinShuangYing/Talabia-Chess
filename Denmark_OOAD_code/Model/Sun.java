package Model;

// Law Chin Keat Part
// Sun Class
public class Sun extends Piece{
    public Sun(){}

    public Sun(int owner, String type, String filepath, int x, int y){
        super(owner, type, filepath, x, y);
    }

    public boolean move(int oldx, int oldy, int newx, int newy, String filepath){
        //check if Sun only move either left, right, up or down with only 1 step
        if((Math.abs(newy-oldy) == 1 && newx-oldx == 0) || (Math.abs(newx-oldx) == 1 && newy-oldy == 0)){
            return true;
        }
        else return false;
    }

    // Sun is not allowed to skip over, but since Sun is always only move with 1 step,
    // if the next step of the Sun is empty, it is valid undoubtedly
    // if the next step of the Sun is other Pieces, it captures that Piece straight away
    // hence skip Over is always equals to true
    public boolean skipOver(int oldx, int oldy, int newx, int newy, PieceButton[][] buttons){
        return true;
    }
}
