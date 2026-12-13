package com.library.ninjagame;

import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.net.URL;
import java.awt.Image;

public class treasure {
    private ImageIcon treasureIcon;
    private int x = -1;
    private int y = -1;
    private int width = 0;
    private int height = 0;

    public treasure() {
        URL treasureUrl = getClass().getClassLoader().getResource("resources/treasure.png");
        if (treasureUrl != null) {
            treasureIcon = new ImageIcon(treasureUrl);
            // Scale the image to 100x100
            Image scaledImage = treasureIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            treasureIcon = new ImageIcon(scaledImage);
            width = 100;
            height = 100;
        } else {
            System.err.println("treasure.png not found in resources folder.");
        }
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public ImageIcon setIconSize(int width, int height) {
        ImageIcon nw = new ImageIcon();
        if (treasureIcon != null) {
            java.awt.Image scaled = treasureIcon.getImage().getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH);
            nw = new ImageIcon(scaled);
            this.width = width;
            this.height = height;
        }
        return nw;
    }

    public ImageIcon getIcon() {
        return setIconSize(width, height);
    }

    public boolean isVisible() { return x > -1 && y > -1 && treasureIcon != null; }

    public void draw(Graphics g) {
        if (isVisible()) {
            g.drawImage(treasureIcon.getImage(), x, y, null);
        }
    }
}
