package main;

import main.objects.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class Renderer extends JPanel {

    private GameManager gameManager;
    private Image backgroundImage;

    public Renderer(GameManager gameManager) {
        this.gameManager = gameManager;
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(gameManager.getBoardWidth(), gameManager.getBoardHeight()));
        setFocusable(true);
        addKeyListener(gameManager);

        loadBackgroundImage();
    }

     private void loadBackgroundImage() {
        try {
            backgroundImage = ImageIO.read(getClass().getResource("/resources/background.png"));
        } catch (IOException e) {
            backgroundImage = null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw background
        if(backgroundImage !=null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        draw(g);
    }

    private void draw(Graphics g) {
        // Paddle
        Paddle paddle = gameManager.getPaddle();
        g.drawImage(paddle.getImage(), paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight(), this);

        // Ball
        Ball ball = gameManager.getBall();
        g.drawImage(ball.getImage(), ball.getX(), ball.getY(), ball.getWidth(), ball.getHeight(), this);

        // Bricks
        for (Brick brick : gameManager.getBricks()) {
            if (brick.isAlive()) {
                g.drawImage(brick.getImage(), brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight(), this);
            }
        }

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 32));
        g.drawString(String.valueOf(gameManager.getScore()), 10, 35);


        // Game Messages
        if (gameManager.isGameOver()) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over: " + gameManager.getScore(), (getWidth() / 2) - 150, getHeight() / 2);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press SPACE to Restart", (getWidth() / 2) - 100, getHeight() / 2 + 30);
        } else if (gameManager.isGameWon()) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("You Win! Score: " + gameManager.getScore(), (getWidth() / 2) - 180, getHeight() / 2);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press SPACE to Restart", (getWidth() / 2) - 100, getHeight() / 2 + 30);
        } else if (!gameManager.isGameStarted()) {
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Press SPACE to Start", (getWidth() / 2) - 100, getHeight() / 2);
        }

        // Request a repaint to animate
        repaint();
    }
}