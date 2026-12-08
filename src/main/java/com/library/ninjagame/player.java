package com.library.ninjagame;

import java.net.URL;
import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

public class player {
    private List<ImageIcon> runFrames = new ArrayList<>();
    private int currentFrame = 0;
    private int frameDelay = 1; // Number of paint calls per frame
    private int frameDelayCounter = 0;
    private int width = 100;
    private int height = 100;
    // Movement and jump properties
    private boolean isJumping = false;
    private int jumpY = 0;
    private int jumpVelocity = 3;
    private int gravity = 18; // (increased to reduce floating time)
    private int jumpStrength = 35; // (decreased to reduce jump height)

    public player() {
        // Load Run__1.png to Run__10.png from resources for running animation
        for (int i = 1; i <= 10; i++) {
            String fileName = String.format("resources/Run__%d.png", i);
            URL imageUrl = getClass().getClassLoader().getResource(fileName);
            if (imageUrl != null) {
                runFrames.add(new ImageIcon(imageUrl));
            } else {
                System.err.println(fileName + " not found in resources folder.");
            }
        }
    }

    // Getters and setters
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void setSize(int width, int height) { this.width = width; this.height = height; }
    public boolean isJumping() { return isJumping; }
    public void setJumping(boolean jumping) { this.isJumping = jumping; }
    public int getJumpY() { return jumpY; }
    public void setJumpY(int jumpY) { this.jumpY = jumpY; }
    public int getJumpVelocity() { return jumpVelocity; }
    public void setJumpVelocity(int jumpVelocity) { this.jumpVelocity = jumpVelocity; }
    public int getGravity() { return gravity; }
    public void setGravity(int gravity) { this.gravity = gravity; }
    public int getJumpStrength() { return jumpStrength; }
    public void setJumpStrength(int jumpStrength) { this.jumpStrength = jumpStrength; }

    /**
     * Shows (paints) the player at the given position, preserving scaling.
     */
    public void show_player(Graphics g, int x, int y) {
        paintPlayer(g, x, y);
        // Advance animation frame
        if (!runFrames.isEmpty()) {
            frameDelayCounter++;
            if (frameDelayCounter >= frameDelay) {
                currentFrame = (currentFrame + 1) % runFrames.size();
                frameDelayCounter = 0;
            }
        }
    }

    public ImageIcon show_player_raw() {
        if (!runFrames.isEmpty()) {
            return runFrames.get(currentFrame);
        }
        return null;
    }

    /**
     * Paints the player icon at the given position, scaled to width/height.
     */
    public void paintPlayer(Graphics g, int x, int y) {
        if (runFrames.isEmpty()) return;
        ImageIcon icon = runFrames.get(currentFrame);
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.drawImage(icon.getImage(), x, y, width, height, null);
        g2d.dispose();
    }
}
