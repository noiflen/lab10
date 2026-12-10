package geometry2d;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
public class DrawableRectangle extends Rectangle {
    public DrawableRectangle(double width, double height, Color color) {
        super(width, height);
        setFill(color);
        setStroke(Color.BLACK);
    }
}