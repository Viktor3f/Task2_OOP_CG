package com.cgvsu.rasterization;

import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;
import java.util.Objects;

public class JavaFxPixelDrawer implements PixelDrawer {
    private final PixelWriter pixelWriter;

    public JavaFxPixelDrawer(PixelWriter pixelWriter) {
        this.pixelWriter = Objects.requireNonNull(pixelWriter, "PixelWriter cannot be null");
    }

    @Override
    public void drawPixel(int x, int y, Color color) {
        pixelWriter.setColor(x, y, color);
    }
}
