package main;

import main.objects.*;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Random; // Import the Random class

import javax.swing.Timer;

public class GameManager extends KeyAdapter implements ActionListener {

    // Game state
    private boolean gameOver = false;
    private boolean gameStarted = false;
    private int score = 0;
    private int brickCount = 0;

    // Board dimensions
    private int boardWidth;
    private int boardHeight;

    // Game objects
    private Paddle paddle;
    private Ball ball;
    private ArrayList<Brick> bricks;

    // Game loop
    private Timer gameLoop;

    //Add a list of brick images and a Random object
    private final String[] BRICK_IMAGE_PATHS = {
        "/resources/brick1.png",
        "/resources/brick2.png",
        "/resources/brick3.png",
        "/resources/brick4.png",
        "/resources/brick5.png",
        "/resources/brick6.png",
        "/resources/brick7.png",
        "/resources/brick8.png",
        "/resources/brick9.png",
    };
    private Random random = new Random();

    // Initial positions and sizes
    private final int TILE_SIZE = 55;
    private final int PADDLE_WIDTH = TILE_SIZE * 4;
    private final int PADDLE_HEIGHT = TILE_SIZE / 2;
    private final int BALL_SIZE = TILE_SIZE / 2;
    private final int BRICK_WIDTH = TILE_SIZE * 3;
    private final int BRICK_HEIGHT = TILE_SIZE;
    private final int BRICK_ROWS = 4;
    private final int BRICK_COLUMNS = 6;


    public GameManager(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        initializeGame();
    }

    private void initializeGame() {
        // ... (rest of the method is unchanged)
        int paddleX = boardWidth / 2 - PADDLE_WIDTH / 2;
        int paddleY = boardHeight - TILE_SIZE * 2;
        paddle = new Paddle(paddleX, paddleY, PADDLE_WIDTH, PADDLE_HEIGHT, TILE_SIZE / 2, boardWidth);

        int ballX = paddle.getX() + (paddle.getWidth() / 2) - (BALL_SIZE / 2);
        int ballY = paddle.getY() - BALL_SIZE;
        ball = new Ball(ballX, ballY, BALL_SIZE, 6, -8);

        bricks = new ArrayList<>();
        createBricks();

        gameLoop = new Timer(1000 / 60, this);
        gameLoop.start();
    }

    public void createBricks() {
        bricks.clear();
        int brickStartX = (boardWidth - (BRICK_COLUMNS * (BRICK_WIDTH + 8))) / 2;
        int brickStartY = 100;
        for (int c = 0; c < BRICK_COLUMNS; c++) {
            for (int r = 0; r < BRICK_ROWS; r++) {
 
                String randomImagePath = BRICK_IMAGE_PATHS[random.nextInt(BRICK_IMAGE_PATHS.length)];

                Brick brick = new Brick(
                        brickStartX + c * (BRICK_WIDTH + 8),
                        brickStartY + r * (BRICK_HEIGHT + 8),
                        BRICK_WIDTH,
                        BRICK_HEIGHT,
                        randomImagePath);
                bricks.add(brick);
            }
        }
        brickCount = bricks.size();
    }

    public void update() {
        if (!gameStarted || gameOver) {
            // Keep the ball on the paddle before the game starts
            ball.setX(paddle.getX() + (paddle.getWidth() / 2) - (ball.getWidth() / 2));
            ball.setY(paddle.getY() - ball.getHeight());
            return;
        }

        paddle.move();
        ball.move();

        // Ball collision with walls
        if (ball.getX() <= 0 || ball.getX() + ball.getWidth() >= boardWidth) {
            ball.reverseVelocityX();
        }
        if (ball.getY() <= 0) {
            ball.reverseVelocityY();
        }
        if (ball.getY() + ball.getHeight() >= boardHeight) {
            gameOver = true; // Game over if ball hits the bottom
        }

        // Ball collision with paddle
        if (detectCollision(ball, paddle)) {
            ball.reverseVelocityY();
        }

        // Ball collision with bricks
        for (Brick brick : bricks) {
            if (brick.isAlive() && detectCollision(ball, brick)) {
                brick.setAlive(false);
                brickCount--;
                score += 100;
                ball.reverseVelocityY();
                break; // Prevent multiple collisions in one frame
            }
        }

        if (brickCount == 0) {
            gameLoop.stop();
        }
    }

    public boolean detectCollision(GameObject a, GameObject b) {
        return a.getBounds().intersects(b.getBounds());
    }

    public void resetGame() {
        gameOver = false;
        gameStarted = false;
        score = 0;

        int paddleX = boardWidth / 2 - PADDLE_WIDTH / 2;
        int paddleY = boardHeight - TILE_SIZE * 2;
        paddle.setX(paddleX);
        paddle.setY(paddleY);

        ball.setX(paddle.getX() + (paddle.getWidth() / 2) - (ball.getWidth() / 2));
        ball.setY(paddle.getY() - ball.getHeight());
        ball.setVelocityX(6);
        ball.setVelocityY(-8);

        createBricks();
        gameLoop.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        update();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.setLeftPressed(true);
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.setRightPressed(true);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.setLeftPressed(false);
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.setRightPressed(false);
        }
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (!gameStarted) {
                gameStarted = true;
            }
            if (gameOver || brickCount == 0) {
                resetGame();
            }
        }
    }

    // Getters for the Renderer and other potential classes
    public Paddle getPaddle() { return paddle; }
    public Ball getBall() { return ball; }
    public ArrayList<Brick> getBricks() { return bricks; }
    public boolean isGameOver() { return gameOver; }
    public boolean isGameWon() { return brickCount == 0; }
    public boolean isGameStarted() { return gameStarted; }
    public int getScore() { return score; }

    public int getBoardWidth() { return boardWidth; }
    public int getBoardHeight() { return boardHeight; }
}