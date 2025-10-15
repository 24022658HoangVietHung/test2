package main;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Board dimensions
        final int TILE_SIZE = 55;
        final int ROWS = 20;
        final int COLUMNS = 20;
        final int BOARD_WIDTH = TILE_SIZE * COLUMNS;
        final int BOARD_HEIGHT = TILE_SIZE * ROWS;

        JFrame frame = new JFrame("Breakout Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        GameManager gameManager = new GameManager(BOARD_WIDTH, BOARD_HEIGHT);
        Renderer renderer = new Renderer(gameManager);

        frame.add(renderer);
        frame.pack();
        frame.setLocationRelativeTo(null); // Center the window
        frame.setVisible(true);

        renderer.requestFocusInWindow(); // Ensure keyboard input is captured
    }
}