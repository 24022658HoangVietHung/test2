package main.objects;

public class Ball extends MoveableObject {

    public Ball(int x, int y, int size, int velocityX, int velocityY) {
        super(x, y, size, size, velocityX, velocityY);
        loadImage("/resources/ball.png");
    }

    public void reverseVelocityX() {
        this.velocityX *= -1;
    }

    public void reverseVelocityY() {
        this.velocityY *= -1;
    }
}