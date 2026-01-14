package com.snakegame;

public class GameBoard {
    private final int width;
    private final int height;
    private Snake snake;
    private Food food;
    private int score;
    private boolean gameOver;

    public GameBoard(int width, int height) {
        this.width = width;
        this.height = height;
        this.score = 0;
        this.gameOver = false;
        initializeGame();
    }

    private void initializeGame() {
        snake = new Snake(width / 2, height / 2);
        food = new Food(width, height);
    }

    public void update() {
        if (gameOver) return;

        snake.move();

        if (food.isEatenBy(snake)) {
            snake.grow();
            score += 10;
            food.generatePosition(width, height);
        }

        if (snake.checkCollision(width, height)) {
            gameOver = true;
        }
    }

    public void reset() {
        score = 0;
        gameOver = false;
        initializeGame();
    }

    public Snake getSnake() {
        return snake;
    }

    public Food getFood() {
        return food;
    }

    public int getScore() {
        return score;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setSnakeDirection(Snake.Direction direction) {
        snake.setNextDirection(direction);
    }
}