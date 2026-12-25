package com.cgvsu.rasterization;

import javafx.scene.paint.Color;
import java.util.Objects;

public class Ellipse {
    private final PixelPoint center;
    private final int semiAxisA;
    private final int semiAxisB;
    private final Color color;

    private Ellipse(PixelPoint center, int semiAxisA, int semiAxisB, Color color) {
        this.center = Objects.requireNonNull(center, "Center cannot be null");
        this.color = Objects.requireNonNull(color, "Color cannot be null");
        if (semiAxisA < 0 || semiAxisB < 0) {
            throw new IllegalArgumentException("Semi-axes cannot be negative");
        }
        this.semiAxisA = semiAxisA;
        this.semiAxisB = semiAxisB;
    }

    public static Ellipse fromCenterAndAxes(PixelPoint center, int semiAxisA, int semiAxisB, Color color) {
        return new Ellipse(center, semiAxisA, semiAxisB, color);
    }

    public static Ellipse fromCenterAndAxes(int centerX, int centerY, int semiAxisA, int semiAxisB, Color color) {
        return fromCenterAndAxes(new PixelPoint(centerX, centerY), semiAxisA, semiAxisB, color);
    }

    public static Ellipse fromBoundingBox(PixelPoint topLeft, int width, int height, Color color) {
        Objects.requireNonNull(topLeft, "Top-left point cannot be null");
        if (width < 0 || height < 0) {
            throw new IllegalArgumentException("Width and height cannot be negative");
        }
        int a = width / 2;
        int b = height / 2;
        PixelPoint center = new PixelPoint(topLeft.getX() + a, topLeft.getY() + b);
        return new Ellipse(center, a, b, color);
    }

    public static Ellipse fromBoundingBox(int x0, int y0, int width, int height, Color color) {
        return fromBoundingBox(new PixelPoint(x0, y0), width, height, color);
    }

    public static Ellipse circle(PixelPoint center, int radius, Color color) {
        return new Ellipse(center, radius, radius, color);
    }

    public static Ellipse circle(int centerX, int centerY, int radius, Color color) {
        return circle(new PixelPoint(centerX, centerY), radius, color);
    }

    public PixelPoint getCenter() {
        return center;
    }

    public int getSemiAxisA() {
        return semiAxisA;
    }

    public int getSemiAxisB() {
        return semiAxisB;
    }

    public Color getColor() {
        return color;
    }
}
