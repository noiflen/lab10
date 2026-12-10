package geometry2d;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
public class DrawableCircle extends Circle {
    public DrawableCircle(double radius, Color color) {
        super(radius);
        setFill(color);
        setStroke(Color.BLACK);
    }
}
