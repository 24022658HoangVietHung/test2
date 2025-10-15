package main.objects;

public class Paddle extends MoveableObject {
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private int boardWidth;

    public Paddle(int x, int y, int width, int height, int velocityX, int boardWidth) {
        super(x, y, width, height, velocityX, 0); // Paddle only moves horizontally
        this.boardWidth = boardWidth;
        loadImage("/resources/paddle.png");
    }

    @Override
    public void move() {
        if (leftPressed && x - velocityX >= 0) {
            x -= velocityX;
        }
        if (rightPressed && x + velocityX + width <= boardWidth) {
            x += velocityX;
        }
    }

    public void setLeftPressed(boolean leftPressed) {
        this.leftPressed = leftPressed;
    }

    public void setRightPressed(boolean rightPressed) {
        this.rightPressed = rightPressed;
    }
}