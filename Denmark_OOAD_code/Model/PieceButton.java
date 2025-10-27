package Model;
import javax.swing.JButton;

// Law Chin Keat Part
// to able to make every Piece into the board as a button directly, we create a class PieceButton and extends JButton, and now we can use PieceButton as JButton with attribute of Piece
public class PieceButton extends JButton{
    private Piece piece;

    public PieceButton(){}

    public PieceButton(Piece piece){
        this.piece = piece;
    }

    public Piece getPiece(){
        return piece;
    }

    public void setPiece(Piece piece){
        this.piece = piece;
    }
}
