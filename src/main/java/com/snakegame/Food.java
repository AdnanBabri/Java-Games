package com.snakegame;

import java.util.Random;

public class Food {
    private int x;
    private int y;
    private final Random random;

    public Food(int width, int height) {
        random = new Random();
        generatePosition(width, height);
    }

    public void generatePosition(int width, int height) {
        x = random.nextInt(width);
        y = random.nextInt(height);
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isEatenBy(Snake snake) {
        int[] head = snake.getHead();
        return head[0] == x && head[1] == y;
    }
}