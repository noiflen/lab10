package shapes;

import geometry2d.DrawableCircle;
import geometry2d.DrawableRectangle;
import javafx.fxml.FXML;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Shape;
import java.util.Random;

public class ShapesController {
    @FXML private Pane canvas;
    private final Random random = new Random();

    @FXML public void initialize() {
        canvas.setMinSize(400, 300);
    }

    private Color getRandomColor() {
        return Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

    @FXML private void addCircle() {
        double r = 20 + random.nextInt(60);
        DrawableCircle circle = new DrawableCircle(r, getRandomColor());
        circle.setCenterX(random.nextDouble() * (canvas.getWidth() - 2 * r) + r);
        circle.setCenterY(random.nextDouble() * (canvas.getHeight() - 2 * r) + r);
        addInteractions(circle);
        canvas.getChildren().add(circle);
    }

    @FXML private void addRectangle() {
        double w = 30 + random.nextInt(70), h = 30 + random.nextInt(70);
        DrawableRectangle rect = new DrawableRectangle(w, h, getRandomColor());
        rect.setX(random.nextDouble() * (canvas.getWidth() - w));
        rect.setY(random.nextDouble() * (canvas.getHeight() - h));
        addInteractions(rect);
        canvas.getChildren().add(rect);
    }

    private void addInteractions(Shape shape) {
        final double[] offset = new double[2];

        shape.setOnMousePressed(event -> {
            offset[0] = event.getSceneX() - shape.getTranslateX();
            offset[1] = event.getSceneY() - shape.getTranslateY();
            shape.toFront(); // Выходит на первый план
        });

        shape.setOnMouseDragged(event -> {
            shape.setTranslateX(event.getSceneX() - offset[0]);
            shape.setTranslateY(event.getSceneY() - offset[1]);
        });

        shape.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.SECONDARY) {
                shape.setFill(getRandomColor());
                event.consume();
            }
        });
    }
}
