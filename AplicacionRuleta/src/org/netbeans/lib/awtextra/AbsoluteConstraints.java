package org.netbeans.lib.awtextra;

import java.awt.Dimension;
import java.awt.Point;

public class AbsoluteConstraints {

    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public AbsoluteConstraints(int x, int y) {
        this(x, y, -1, -1);
    }

    public AbsoluteConstraints(Point position) {
        this(position.x, position.y, -1, -1);
    }

    public AbsoluteConstraints(Point position, Dimension size) {
        this(position.x, position.y, size.width, size.height);
    }

    public AbsoluteConstraints(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
