package Model;

import java.awt.Image;

//Teong Zhong Ming Part

//Create a interface observer class for observe changes in model, will be implemented by GamePanel
public interface GamePanelListener{

    public void onPanelRemove();
    public void onButtonRemove(int i,int j);
    public void onInitiateFlippedBoard(PieceButton[][] buttons);
    public void onSetGreenBackground(int i, int j);
    public void onSetWhiteBackground(int i, int j);
    public void onSetIcon(PieceButton button, Image image);
    public void onRepaint(PieceButton button);
    public void onRepaint(int i, int j);
    public void onSetEnabled(int i, int j);
}
