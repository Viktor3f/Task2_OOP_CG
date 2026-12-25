package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

public interface PixelDrawer {
    void drawPixel(int x, int y, Color color);
}
