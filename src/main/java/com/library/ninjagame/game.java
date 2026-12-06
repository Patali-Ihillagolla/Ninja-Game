package com.library.ninjagame;

import javax.swing.*;
import java.awt.*;
import java.awt.image.*;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;

// JavaFX for sound
import javafx.embed.swing.JFXPanel;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class game {
    private boolean showStartScreen = true;
    // JavaFX MediaPlayers for sound
    private MediaPlayer bgMusicPlayer;
    private MediaPlayer onTheWayPlayer;
    private MediaPlayer jumpPlayer;

    // JavaFX must be initialized once in a Swing app
    static {
        new JFXPanel();
    }

    private void playBackgroundMusic() {
        SwingUtilities.invokeLater(() -> {
            try {
                // Stop previous music if playing
                if (bgMusicPlayer != null) {
                    bgMusicPlayer.stop();
                }
                if (onTheWayPlayer != null) {
                    onTheWayPlayer.stop();
                }
                // Play ontheway.m4a as background music
                if (onTheWayPlayer == null) {
                    URL musicUrl = getClass().getClassLoader().getResource("resources/ontheway.m4a");
                    if (musicUrl != null) {
                        Media media = new Media(musicUrl.toURI().toString());
                        onTheWayPlayer = new MediaPlayer(media);
                        onTheWayPlayer.setCycleCount(MediaPlayer.INDEFINITE);
                    }
                }
                if (onTheWayPlayer != null) {
                    onTheWayPlayer.stop();
                    onTheWayPlayer.play();
                }
            } catch (Exception e) {
                System.err.println("Could not play ontheway.m4a: " + e.getMessage());
            }
        });
    }

    private void playJumpSound() {
        SwingUtilities.invokeLater(() -> {
            try {
                if (jumpPlayer == null) {
                    URL jumpUrl = getClass().getClassLoader().getResource("resources/jump.mp3");
                    if (jumpUrl != null) {
                        Media media = new Media(jumpUrl.toURI().toString());
                        jumpPlayer = new MediaPlayer(media);
                    }
                }
                if (jumpPlayer != null) {
                    jumpPlayer.stop();
                    jumpPlayer.play();
                }
            } catch (Exception e) {
                System.err.println("Could not play jump sound: " + e.getMessage());
            }
        });
    }

    boolean enemyPassed = false;
    int score = 0;
    int treasureScore = 100; // Show treasure after this score
    treasure treasureObj = new treasure(); // Using treasureObj for all treasure logic
    boolean reachedTreasure = false;
    boolean gameOver = false;
    int treasureCount = 0;

    public void Load_Game() {
        JFrame frame = new JFrame("Ninja Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Frame size will be set after image is loaded

        // Custom JPanel to paint and scroll background
        int headerHeight = 100;
        int footerHeight = 50;
        enemy enemyObj = new enemy();
        player playerObj = new player();
        JPanel panel = new JPanel() {
            BufferedImage bgImage;
            int bgX = 0;
            int scrollSpeed = 12; // pixels per frame (increased by 1.5x from 8)
            int imgWidth = 0;
            int imgHeight = 0;
            int speedIncreaseInterval = 200; // ms (decreased by 1.5x from 300 for faster enemy speed increases)
            long lastSpeedIncrease = System.currentTimeMillis();
            boolean[] animationStarted = new boolean[] { false };
            {
                try {
                    URL imageUrl = getClass().getClassLoader().getResource("resources/background.jpg");
                    if (imageUrl != null) {
                        bgImage = ImageIO.read(imageUrl);
                        imgWidth = bgImage.getWidth();
                        imgHeight = bgImage.getHeight();
                        // Set frame size to image size plus header and footer
                        frame.setSize(imgWidth, imgHeight + headerHeight + footerHeight);
                    } else {
                        System.err.println("background.jpg not found in resources folder.");
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            // Timer for animation
            {
                new Timer(11, e -> { // (decreased by 1.5x from 16 for faster game loop)
                    // Ensure jumpStrength is enough to clear the enemy
                    int minJumpHeight = (int) (enemyObj.getHeight() * 1.5);
                    int requiredStrength = (int) Math.ceil(Math.sqrt(2 * playerObj.getGravity() * minJumpHeight));
                    if (playerObj.getJumpStrength() < requiredStrength) {
                        playerObj.setJumpStrength(requiredStrength);
                    }
                    if (imgWidth > 0 && animationStarted[0] && !gameOver) {
                        score++;
                        // Debug: print when score hits 1000
                        if (score == 1000) {
                            System.out.println("DEBUG: Score reached 1000. Treasure icon: "
                                    + treasureObj.getIcon() + ", X: " + treasureObj.getX()
                                    + ", Y: " + treasureObj.getY());
                        }
                        // Place treasure after a certain score, keep it stationary
                        if (score >= treasureScore && treasureObj.getIcon() != null) {
                            System.out.println("Treasure icon received");
                            if (treasureObj.getX() == -1) {
                                // Place treasure just inside the right edge, at same ground level as player
                                int tx = imgWidth - treasureObj.getWidth() - 40;
                                int headerHeight = 70;
                                int footerHeight = 50;
                                int h = imgHeight + headerHeight + footerHeight;
                                int bgAreaHeight = h - headerHeight - footerHeight;
                                int y = headerHeight;
                                int groundY = y + bgAreaHeight - playerObj.getHeight() + 30;
                                int ty = groundY + (playerObj.getHeight() - treasureObj.getHeight());
                                treasureObj.setX(tx);
                                treasureObj.setY(ty);
                                System.out.println("Debug:" + tx + "," + ty + "," + groundY);
                            }
                            // Move treasure to the left as the world scrolls, but stop at a minimum X
                            if (treasureObj.getX() > 20) {
                                treasureObj.setX(treasureObj.getX() - scrollSpeed);
                            }
                        }
                        // Treasure collision
                        if (treasureObj.getIcon() != null && score >= treasureScore) {
                            int playerX = 20;
                            int headerHeight = 70;
                            int footerHeight = 50;
                            int h = imgHeight + headerHeight + footerHeight;
                            int bgAreaHeight = h - headerHeight - footerHeight;
                            int y = headerHeight;
                            int groundY = y + bgAreaHeight - playerObj.getHeight() + 30;
                            int playerY = groundY + playerObj.getJumpY();
                            Rectangle playerRect = new Rectangle(
                                    playerX, playerY, playerObj.getWidth(), playerObj.getHeight());
                            Rectangle treasureRect = new Rectangle(
                                    treasureObj.getX(), treasureObj.getY(),
                                    treasureObj.getWidth(), treasureObj.getHeight());
                            if (playerRect.intersects(treasureRect)) {
                                treasureCount++;
                                treasureScore += 100;
                                treasureObj.setX(-1);
                                treasureObj.setY(-1);
                            }
                        }
                        // Increase enemy speed over time
                        long now = System.currentTimeMillis();
                        if (now - lastSpeedIncrease > speedIncreaseInterval) {
                            if (enemyObj.getSpeed() < enemyObj.getMaxSpeed()) {
                                enemyObj.setSpeed(enemyObj.getSpeed() + 1);
                                playerObj.setJumpStrength(35 + (enemyObj.getSpeed() - enemyObj.getMinSpeed()));
                            }
                            lastSpeedIncrease = now;
                        }
                        bgX -= scrollSpeed;
                        if (bgX <= -imgWidth) {
                            bgX += imgWidth;
                        }
                        // Move enemy
                        enemyObj.setX(enemyObj.getX() - enemyObj.getSpeed());
                        // Check if enemy passed the player
                        int px = 20;
                        if (!enemyPassed && enemyObj.getX() + enemyObj.getWidth() < px) {
                            score++;
                            enemyPassed = true;
                        }
                        if (enemyObj.getX() + enemyObj.getWidth() < 0) {
                            enemyObj.setX(getWidth());
                            enemyPassed = false;
                        }
                        // Handle jump
                        if (playerObj.isJumping()) {
                            playerObj.setJumpY(playerObj.getJumpY() + playerObj.getJumpVelocity());
                            playerObj.setJumpVelocity(playerObj.getJumpVelocity() + playerObj.getGravity());
                            int minJumpY = -getHeight() / 2;
                            if (playerObj.getJumpY() < minJumpY) {
                                playerObj.setJumpY(minJumpY);
                            }
                            if (playerObj.getJumpY() >= 0) {
                                playerObj.setJumpY(0);
                                playerObj.setJumping(false);
                            }
                        }
                        // Collision detection
                        int playerX = 20;
                        int headerHeight = 70;
                        int footerHeight = 50;
                        int h = imgHeight + headerHeight + footerHeight;
                        int bgAreaHeight = h - headerHeight - footerHeight;
                        int y = headerHeight;
                        int groundY = y + bgAreaHeight - playerObj.getHeight() + 30;
                        int playerY = groundY + playerObj.getJumpY();
                        int enemyYOffset = 70;
                        int scaledEnemyHeight = enemyObj.getHeight();
                        int enemyY = y + bgAreaHeight - scaledEnemyHeight + enemyYOffset;
                        int playerRectMargin = 30;
                        int enemyRectMargin = 30;
                        Rectangle playerRect = new Rectangle(
                                playerX + playerRectMargin,
                                playerY + playerRectMargin,
                                Math.max(1, playerObj.getWidth() - 2 * playerRectMargin),
                                Math.max(1, playerObj.getHeight() - 2 * playerRectMargin));
                        Rectangle enemyRect = new Rectangle(
                                enemyObj.getX() + enemyRectMargin,
                                enemyY + enemyRectMargin,
                                Math.max(1, enemyObj.getWidth() - 2 * enemyRectMargin),
                                Math.max(1, enemyObj.getHeight() - 2 * enemyRectMargin));
                        if (playerRect.intersects(enemyRect) && !playerObj.isJumping()) {
                            gameOver = true;
                        }
                        repaint();
                    }
                }).start();
            }

            // Key listener to start animation on Enter
            {
                setFocusable(true);
                addKeyListener(new java.awt.event.KeyAdapter() {
                    @Override
                    public void keyPressed(java.awt.event.KeyEvent e) {
                        if (showStartScreen) {
                            if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                                showStartScreen = false;
                                animationStarted[0] = true;
                                repaint();
                            }
                            return;
                        }
                        // Play Again logic
                        if (gameOver && e.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                            // Reset all game state for a true restart
                            score = 0;
                            treasureCount = 0;
                            treasureScore = 500;
                            enemyPassed = false;
                            treasureObj.setX(-1);
                            treasureObj.setY(-1);
                            reachedTreasure = false;
                            gameOver = false;
                            // Reset enemy and player positions and speeds
                            enemyObj.setX(getWidth());
                            enemyObj.setSpeed(enemyObj.getMinSpeed());
                            lastSpeedIncrease = System.currentTimeMillis();
                            playerObj.setJumping(false);
                            playerObj.setJumpY(0);
                            playerObj.setJumpVelocity(0);
                            playerObj.setJumpStrength(35);
                            bgX = 0;
                            // Resume animation
                            animationStarted[0] = true;
                            repaint();
                            return;
                        }
                        if (e.getKeyCode() == java.awt.event.KeyEvent.VK_SPACE
                                && !playerObj.isJumping() && !gameOver) {
                            playerObj.setJumping(true);
                            playerObj.setJumpVelocity(-playerObj.getJumpStrength());
                            playJumpSound();
                        }
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                int w = getWidth();
                int h = getHeight();
                int level = treasureCount == 0 ? 1 : (int) (Math.log(treasureCount) / Math.log(2)) + 1;
                if (showStartScreen) {
                    g.setColor(Color.BLACK);
                    g.fillRect(0, 0, w, h);
                    g.setColor(Color.WHITE);
                    g.setFont(new Font("Arial", Font.BOLD, 40));
                    String title = "Ninja Girl Adventure";
                    FontMetrics fm = g.getFontMetrics();
                    g.drawString(title, (w - fm.stringWidth(title)) / 2, h / 3);
                    g.setFont(new Font("Arial", Font.PLAIN, 24));
                    String msg1 = "Press ENTER to Start";
                    g.drawString(msg1, (w - g.getFontMetrics().stringWidth(msg1)) / 2, h / 2);
                    g.setFont(new Font("Arial", Font.PLAIN, 18));
                    String msg2 = "Use SPACE to Jump. Avoid enemies. Reach the treasure!";
                    g.drawString(msg2, (w - g.getFontMetrics().stringWidth(msg2)) / 2, h / 2 + 40);
                    return;
                }
                // ...existing code for drawing game, header, actors, etc...
                // Draw treasure (moved below, after player/enemy)
                // ...existing code for header, background, player, enemy, game over...
                // Draw footer (background for debug line)
                g.setColor(Color.black);
                g.fillRect(0, h - footerHeight, w, footerHeight);
                // Draw header last so it is always on top
                g.setColor(Color.BLACK);
                g.fillRect(0, 0, getWidth(), headerHeight);
                // Draw game name centered in header
                g.setColor(Color.WHITE);
                g.setFont(new Font("Arial", Font.BOLD, 22));
                String gameName = "Ninja Girl Adventure";
                FontMetrics fmName = g.getFontMetrics();
                int nameX = (getWidth() - fmName.stringWidth(gameName)) / 2;
                int nameY = 28;
                g.drawString(gameName, nameX, nameY);
                // Draw score in header below game name
                g.setFont(new Font("Arial", Font.BOLD, 18));
                String scoreText = "Score: " + score;
                FontMetrics fmScore = g.getFontMetrics();
                int scoreX = (getWidth() - fmScore.stringWidth(scoreText)) / 2;
                int scoreY = 52;
                g.drawString(scoreText, scoreX, scoreY);
                // Draw treasure count below score
                g.setFont(new Font("Arial", Font.BOLD, 16));
                String treasureText = "Treasures: " + treasureCount;
                FontMetrics fmTreasure = g.getFontMetrics();
                int treasureX = (getWidth() - fmTreasure.stringWidth(treasureText)) / 2;
                int treasureY = 72;
                g.drawString(treasureText, treasureX, treasureY);
                // Draw level and next treasures
                int nextTreasures = (int) Math.pow(2, level);
                String levelText = "Level: " + level + " | Next: " + nextTreasures + " treasures";
                g.setFont(new Font("Arial", Font.BOLD, 14));
                FontMetrics fmLevel = g.getFontMetrics();
                int levelX = (getWidth() - fmLevel.stringWidth(levelText)) / 2;
                int levelY = 90;
                g.drawString(levelText, levelX, levelY);
                // Draw level completion target in header (right-aligned)
                g.setFont(new Font("Arial", Font.BOLD, 16));
                String targetText = "Target: " + treasureScore;
                FontMetrics fmTarget = g.getFontMetrics();
                int targetX = getWidth() - fmTarget.stringWidth(targetText) - 20;
                int targetY = 52;
                g.setColor(Color.LIGHT_GRAY);
                g.drawString(targetText, targetX, targetY);
                // Draw background image(s) in the middle
                if (bgImage != null && imgWidth > 0) {
                    int x = bgX;
                    int y = headerHeight;
                    int bgAreaHeight = h - headerHeight - footerHeight;
                    while (x < w) {
                        g.drawImage(bgImage, x, y, this);
                        x += imgWidth;
                    }
                    if (bgX > 0) {
                        g.drawImage(bgImage, bgX - imgWidth, y, this);
                    }

                    // Draw player and enemy at ground level
                    int playerX = 20;
                    int groundY = y + bgAreaHeight - playerObj.getHeight() + 30;
                    int playerY = groundY + playerObj.getJumpY();
                    playerObj.show_player(g, playerX, playerY);

                    int enemyYOffset = 70;
                    int scaledEnemyHeight = enemyObj.getHeight();
                    int enemyY = y + bgAreaHeight - scaledEnemyHeight + enemyYOffset;
                    enemyObj.show_enemy(g, enemyObj.getX(), enemyY);

                    // Draw treasure on top of player/enemy
                    if (treasureObj.getIcon() != null && score >= treasureScore
                            && treasureObj.getX() > -1 && treasureObj.getY() > -1) {
                        treasureObj.draw(g);
                    }

                    // Game over message
                    if (gameOver) {
                        g.setColor(Color.RED);
                        g.setFont(new Font("Arial", Font.BOLD, 48));
                        g.drawString("Game Over!", w / 2 - 150, h / 2);
                        g.setFont(new Font("Arial", Font.PLAIN, 24));
                        g.setColor(Color.WHITE);
                        g.drawString("You reached Level " + level + ". Congratulations!", w / 2 - 200, h / 2 + 40);
                        g.drawString("Press ENTER to Play Again", w / 2 - 150, h / 2 + 70);
                    }
                }
            }
        };
        frame.setContentPane(panel);
        frame.setVisible(true);
        playBackgroundMusic();
    }
}
