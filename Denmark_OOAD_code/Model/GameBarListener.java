package Model;

//Teong Zhong Ming Part

//Create a interface observer class for observe changes in model, will be implemented by GameBar 
public interface GameBarListener{
    
    public void onTurnUpdate();
    public void onGameEnd();
}
