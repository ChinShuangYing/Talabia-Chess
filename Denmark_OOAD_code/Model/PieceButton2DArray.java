package Model;

//Teong Zhong Ming Part

//class for initialize 2D PieceButton
public class PieceButton2DArray {
    private PieceButton[][] buttons;

    //initialize 2D PieceButton
    public PieceButton2DArray() {
        buttons = new PieceButton[][] { 
            {new PieceButton(new Plus(2, "Plus", "images/blue_plus.png", 0, 0)), new PieceButton(new Hourglass(2, "Hourglass", "images/blue_hourglass.png", 0, 1)), new PieceButton(new Time(2, "Time", "images/blue_time.png", 0, 2)), new PieceButton(new Sun(2, "Sun", "images/blue_sun.png", 0, 3)), new PieceButton(new Time(2, "Time", "images/blue_time.png", 0, 4)), new PieceButton(new Hourglass(2, "Hourglass", "images/blue_hourglass.png", 0, 5)), new PieceButton(new Plus(2, "Plus", "images/blue_plus.png", 0, 6))},
            {new PieceButton(new Point(2, "Point", "images/blue_pointdown.png", 1, 0)), new PieceButton(new Point(2, "Point", "images/blue_pointdown.png", 1, 1)), new PieceButton(new Point(2, "Point", "images/blue_pointdown.png", 1, 2)), new PieceButton(new Point(2, "Point", "images/blue_pointdown.png", 1, 3)), new PieceButton(new Point(2, "Point", "images/blue_pointdown.png", 1, 4)), new PieceButton(new Point(2, "Point", "images/blue_pointdown.png", 1, 5)), new PieceButton(new Point(2, "Point", "images/blue_pointdown.png", 1, 6))},
            {new PieceButton(new Empty(0, "Empty", null,2, 0)), new PieceButton(new Empty(0, "Empty", null,2, 1)), new PieceButton(new Empty(0, "Empty", null,2, 2)), new PieceButton(new Empty(0, "Empty", null,2, 3)), new PieceButton(new Empty(0, "Empty", null,2, 4)), new PieceButton(new Empty(0, "Empty", null,2, 5)), new PieceButton(new Empty(0, "Empty", null,2, 6))},
            {new PieceButton(new Empty(0, "Empty", null,3, 0)), new PieceButton(new Empty(0, "Empty", null,3, 1)), new PieceButton(new Empty(0, "Empty", null,3, 2)), new PieceButton(new Empty(0, "Empty", null,3, 3)), new PieceButton(new Empty(0, "Empty", null,3, 4)), new PieceButton(new Empty(0, "Empty", null,3, 5)), new PieceButton(new Empty(0, "Empty", null,3, 6))},            
            {new PieceButton(new Point(1, "Point", "images/yellow_pointup.png", 4, 0)), new PieceButton(new Point(1, "Point", "images/yellow_pointup.png", 4, 1)), new PieceButton(new Point(1, "Point", "images/yellow_pointup.png", 4, 2)), new PieceButton(new Point(1, "Point", "images/yellow_pointup.png", 4, 3)), new PieceButton(new Point(1, "Point", "images/yellow_pointup.png", 4, 4)), new PieceButton(new Point(1, "Point", "images/yellow_pointup.png", 4, 5)), new PieceButton(new Point(1, "Point", "images/yellow_pointup.png", 4, 6))},
            {new PieceButton(new Plus(1, "Plus", "images/yellow_plus.png", 5, 0)), new PieceButton(new Hourglass(1, "Hourglass", "images/yellow_hourglass.png", 5, 1)), new PieceButton(new Time(1, "Time", "images/yellow_time.png", 5, 2)), new PieceButton(new Sun(1, "Sun", "images/yellow_sun.png", 5, 3)), new PieceButton(new Time(1, "Time", "images/yellow_time.png", 5, 4)), new PieceButton(new Hourglass(1, "Hourglass", "images/yellow_hourglass.png", 5, 5)), new PieceButton(new Plus(1, "Plus", "images/yellow_plus.png", 5, 6))},
        };
    }

    //getter function
    public PieceButton[][] getButtons() {
        return buttons;
    }

    //setter function
    public void setButtons(PieceButton[][] buttons) {
        this.buttons = buttons;
    }
}
