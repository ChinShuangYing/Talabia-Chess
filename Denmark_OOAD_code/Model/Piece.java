package Model;

// Law Chin Keat Part
// Piece class is an abstract superclass for all the types of pieces in this game, polymorphism is implementable with it
public abstract class Piece {
    // every type of Piece has these 5 attributes
    private int owner; // determine the owner of the Piece
    private String type; // determine which type the Piece it is, is Plus, Point or ...., we didn't use instance of is because we need to create an object based on the type while load game, without this type attribute, we cannot determine which class to use to create for this Piece while loading saved game
    private String filepath; // determine the filepath to show the image of the Piece
    private int x; // the coordinate of x
    private int y; // the coordinate of y

    public Piece() {
    }

    public Piece(int owner, String type, String filepath, int x, int y) {
        this.owner = owner;
        this.type = type;
        this.filepath = filepath;
        this.x = x;
        this.y = y;
    }

    public int getOwner(){
        return owner;
    }

    public String getType(){
        return type;
    }

    public String getFilePath(){
        return filepath;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public void setX(int x){
        this.x = x;
    }

    public void setY(int y){
        this.y = y;
    }

    public void setFilePath(String filepath){
        this.filepath = filepath;
    }

    public void setType(String type){
        this.type = type;
    }

    // every Piece need to implement their own move and skipOver
    public abstract boolean move(int oldx, int oldy, int newx, int newy, String filepath);
    public abstract boolean skipOver(int oldx, int oldy, int newx, int newy, PieceButton[][] buttons);
}