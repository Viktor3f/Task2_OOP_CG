package com.cgvsu.rasterizationfxapp;

import com.cgvsu.rasterization.Ellipse;
import com.cgvsu.rasterization.EllipseDrawer;
import com.cgvsu.rasterization.JavaFxPixelDrawer;
import com.cgvsu.rasterization.MidpointEllipseDrawer;
import com.cgvsu.rasterization.PixelDrawer;
import com.cgvsu.rasterization.PixelPoint;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.util.List;

public class RasterizationController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Canvas canvas;

    @FXML
    private void initialize() {
        anchorPane.prefWidthProperty().addListener((ov, oldValue, newValue) -> canvas.setWidth(newValue.doubleValue()));
        anchorPane.prefHeightProperty().addListener((ov, oldValue, newValue) -> canvas.setHeight(newValue.doubleValue()));

        GraphicsContext gc = canvas.getGraphicsContext2D();

        PixelDrawer pixelDrawer = new JavaFxPixelDrawer(gc.getPixelWriter());
        EllipseDrawer ellipseDrawer = new MidpointEllipseDrawer(pixelDrawer);

        for (Ellipse ellipse : createTestEllipses()) {
            ellipseDrawer.drawEllipse(ellipse);
        }
    }

    private List<Ellipse> createTestEllipses() {
        return List.of(
                Ellipse.fromCenterAndAxes(200, 150, 120, 60, Color.BLUE),
                Ellipse.fromCenterAndAxes(new PixelPoint(450, 200), 50, 130, Color.RED),
                Ellipse.circle(new PixelPoint(200, 380), 80, Color.GREEN),
                Ellipse.fromBoundingBox(350, 360, 220, 100, Color.PURPLE)
        );
    }
}
