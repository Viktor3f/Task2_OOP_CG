package com.cgvsu.rasterization;

import javafx.scene.paint.Color;
import java.util.Objects;

public class MidpointEllipseDrawer implements EllipseDrawer {
    private final PixelDrawer pixelDrawer;

    public MidpointEllipseDrawer(PixelDrawer pixelDrawer) {
        this.pixelDrawer = Objects.requireNonNull(pixelDrawer, "PixelDrawer cannot be null");
    }

    @Override
    public void drawEllipse(Ellipse ellipse) {
        Objects.requireNonNull(ellipse, "Ellipse cannot be null");

        int xc = ellipse.getCenter().getX();
        int yc = ellipse.getCenter().getY();
        int a = ellipse.getSemiAxisA();
        int b = ellipse.getSemiAxisB();
        Color color = ellipse.getColor();

        if (drawDegenerateCaseIfNeeded(xc, yc, a, b, color)) {
            return;
        }

        double a2 = (double) a * a;
        double b2 = (double) b * b;

        int x = 0;
        int y = b;

        double dx = 2 * b2 * x;
        double dy = 2 * a2 * y;

        double d1 = b2 - (a2 * b) + (0.25 * a2);
        while (dx < dy) {
            plotSymmetricPoints(xc, yc, x, y, color);

            if (d1 < 0) {
                x++;
                dx += 2 * b2;
                d1 += dx + b2;
            } else {
                x++;
                y--;
                dx += 2 * b2;
                dy -= 2 * a2;
                d1 += dx - dy + b2;
            }
        }

        double d2 = (b2 * (x + 0.5) * (x + 0.5))
                + (a2 * (y - 1) * (y - 1))
                - (a2 * b2);

        while (y >= 0) {
            plotSymmetricPoints(xc, yc, x, y, color);

            if (d2 > 0) {
                y--;
                dy -= 2 * a2;
                d2 += a2 - dy;
            } else {
                y--;
                x++;
                dx += 2 * b2;
                dy -= 2 * a2;
                d2 += dx - dy + a2;
            }
        }
    }

    private boolean drawDegenerateCaseIfNeeded(int xc, int yc, int a, int b, Color color) {
        if (a == 0 && b == 0) {
            pixelDrawer.drawPixel(xc, yc, color);
            return true;
        }
        if (a == 0) {
            for (int y = yc - b; y <= yc + b; y++) {
                pixelDrawer.drawPixel(xc, y, color);
            }
            return true;
        }
        if (b == 0) {
            for (int x = xc - a; x <= xc + a; x++) {
                pixelDrawer.drawPixel(x, yc, color);
            }
            return true;
        }
        return false;
    }

    private void plotSymmetricPoints(int xc, int yc, int x, int y, Color color) {
        pixelDrawer.drawPixel(xc + x, yc + y, color);
        pixelDrawer.drawPixel(xc - x, yc + y, color);
        pixelDrawer.drawPixel(xc + x, yc - y, color);
        pixelDrawer.drawPixel(xc - x, yc - y, color);
    }
}
