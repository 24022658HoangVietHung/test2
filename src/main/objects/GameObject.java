package main.objects;

import java.awt.Rectangle;
import java.io.IOException;
import java.awt.Image;
import javax.imageio.ImageIO;

public class GameObject {
    protected int x, y, width, height;
    protected boolean alive = true;
    protected Image image;

    public GameObject(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    protected void loadImage(String imagePath) {
        try {
            image = ImageIO.read(getClass().getResource(imagePath));
        } catch (IOException e) {
            System.err.println("Failed to load image: " + imagePath);
            e.printStackTrace();
        }
    }

    public Image getImage() {
        return image;
    }
    
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}