package main.objects;

public class MoveableObject extends GameObject {
    protected int velocityX;
    protected int velocityY;

    public MoveableObject(int x, int y, int width, int height, int velocityX, int velocityY) {
        super(x, y, width, height);
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    public void move() {
        x += velocityX;
        y += velocityY;
    }

    public int getVelocityX() {
        return velocityX;
    }

    public void setVelocityX(int velocityX) {
        this.velocityX = velocityX;
    }

    public int getVelocityY() {
        return velocityY;
    }

    public void setVelocityY(int velocityY) {
        this.velocityY = velocityY;
    }
}
