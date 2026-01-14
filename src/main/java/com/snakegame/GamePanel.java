package com.snakegame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GamePanel extends JPanel {
    private static final int TILE_SIZE = 20;
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    private static final int GAME_SPEED = 100;

    private final GameBoard gameBoard;
    private Timer gameTimer;

    public GamePanel() {
        gameBoard = new GameBoard(WIDTH, HEIGHT);
        setPreferredSize(new Dimension(WIDTH * TILE_SIZE, HEIGHT * TILE_SIZE + 40));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e);
            }
        });

        startGame();
    }

    private void startGame() {
        gameTimer = new Timer(GAME_SPEED, e -> {
            gameBoard.update();
            repaint();
        });
        gameTimer.start();
    }

    private void handleKeyPress(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                gameBoard.setSnakeDirection(Snake.Direction.UP);
                break;
            case KeyEvent.VK_DOWN:
                gameBoard.setSnakeDirection(Snake.Direction.DOWN);
                break;
            case KeyEvent.VK_LEFT:
                gameBoard.setSnakeDirection(Snake.Direction.LEFT);
                break;
            case KeyEvent.VK_RIGHT:
                gameBoard.setSnakeDirection(Snake.Direction.RIGHT);
                break;
            case KeyEvent.VK_SPACE:
                if (gameBoard.isGameOver()) {
                    gameBoard.reset();
                }
                break;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        drawSnake(g2d);
        drawFood(g2d);
        drawScore(g2d);

        if (gameBoard.isGameOver()) {
            drawGameOver(g2d);
        }
    }

    private void drawSnake(Graphics2D g) {
        g.setColor(Color.GREEN);
        for (int[] segment : gameBoard.getSnake().getBody()) {
            g.fillRect(segment[0] * TILE_SIZE, segment[1] * TILE_SIZE, TILE_SIZE - 1, TILE_SIZE - 1);
        }
    }

    private void drawFood(Graphics2D g) {
        g.setColor(Color.RED);
        Food food = gameBoard.getFood();
        g.fillRect(food.getX() * TILE_SIZE, food.getY() * TILE_SIZE, TILE_SIZE - 1, TILE_SIZE - 1);
    }

    private void drawScore(Graphics2D g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Score: " + gameBoard.getScore(), 10, getHeight() - 10);
    }

    private void drawGameOver(Graphics2D g) {
        g.setColor(new Color(0, 0, 0, 200));
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        String gameOverText = "GAME OVER";
        FontMetrics metrics = g.getFontMetrics();
        int x = (getWidth() - metrics.stringWidth(gameOverText)) / 2;
        int y = ((getHeight() - metrics.getHeight()) / 2) + metrics.getAscent();
        g.drawString(gameOverText, x, y);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        String scoreText = "Final Score: " + gameBoard.getScore();
        metrics = g.getFontMetrics();
        x = (getWidth() - metrics.stringWidth(scoreText)) / 2;
        y = y + 50;
        g.drawString(scoreText, x, y);

        String restartText = "Press SPACE to restart";
        metrics = g.getFontMetrics();
        x = (getWidth() - metrics.stringWidth(restartText)) / 2;
        y = y + 30;
        g.drawString(restartText, x, y);
    }
}