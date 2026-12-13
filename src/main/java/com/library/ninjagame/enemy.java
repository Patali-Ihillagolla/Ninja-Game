// ...existing code...
package com.library.ninjagame;

import javax.swing.ImageIcon;
import java.net.URL;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class enemy {
    private ImageIcon enemyIcon;
    private int width = 200;
    private int height = 200;
    private int xPos = 800;
    private int yPos = 0;
    private int speed = 15; // (increased by 1.5x from 10)
    private int minSpeed = 15; // (increased by 1.5x from 10)
    private int maxSpeed = 60; // (increased by 1.5x from 40)

    public enemy() {
        // Load enemy.gif from resources
        URL imageUrl = getClass().getClassLoader().getResource("resources/enemy.gif");
        if (imageUrl != null) {
            enemyIcon = new ImageIcon(imageUrl);
        } else {
            System.err.println("enemy.gif not found in resources folder.");
        }
    }

    // Getters and setters
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void setSize(int width, int height) { this.width = width; this.height = height; }
    public int getX() { return xPos; }
    public void setX(int x) { this.xPos = x; }
    public int getY() { return yPos; }
    public void setY(int y) { this.yPos = y; }
    public int getSpeed() { return speed; }
    public void setSpeed(int speed) { this.speed = speed; }
    public int getMinSpeed() { return minSpeed; }
    public void setMinSpeed(int minSpeed) { this.minSpeed = minSpeed; }
    public int getMaxSpeed() { return maxSpeed; }
    public void setMaxSpeed(int maxSpeed) { this.maxSpeed = maxSpeed; }

    /**
     * Shows (paints) the enemy at the given position, preserving animation and scaling.
     */
    public void show_enemy(Graphics g, int x, int y) {
        paintEnemy(g, x, y);
    }

    /**
     * Paints the enemy icon at the given position, scaled to width/height, preserving animation.
     */
    public void paintEnemy(Graphics g, int x, int y) {
        if (enemyIcon == null) return;
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.drawImage(enemyIcon.getImage(), x, y, width, height, null);
        g2d.dispose();
    }
}
