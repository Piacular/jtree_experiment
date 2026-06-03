package customJTree;

import javax.swing.*;
import java.awt.*;

public class CircleIcon implements Icon {

    private final int size;
    private final Color fillColor;
    private final Color borderColor;

    public CircleIcon(int size, Color fillColor, Color borderColor) {
        this.size = size;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        Graphics2D graphics = (Graphics2D) g.create();

        graphics.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        graphics.setColor(fillColor);
        graphics.fillOval(x, y, size - 1, size - 1);

        graphics.setColor(borderColor);
        graphics.drawOval(x, y, size - 1, size - 1);

        graphics.dispose();
    }

    @Override
    public int getIconWidth() {
        return size;
    }

    @Override
    public int getIconHeight() {
        return size;
    }
}