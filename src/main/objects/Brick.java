package main.objects;

public class Brick extends GameObject {
    public Brick(int x, int y, int width, int height, String imagePath) {
        super(x, y, width, height);
        loadImage(imagePath);
    }

}