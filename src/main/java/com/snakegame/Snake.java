package com.snakegame;

import java.util.*;

public class Snake {
    private final List<int[]> body;
    private Direction direction;
    private Direction nextDirection;

    public enum Direction {
        UP(0, -1), DOWN(0, 1), LEFT(-1, 0), RIGHT(1, 0);

        public final int dx, dy;

        Direction(int dx, int dy) {
            this.dx = dx;
            this.dy = dy;
        }
    }

    public Snake(int startX, int startY) {
        body = new ArrayList<>();
        body.add(new int[]{startX, startY});
        body.add(new int[]{startX - 1, startY});
        body.add(new int[]{startX - 2, startY});
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
    }

    public void move() {
        direction = nextDirection;
        int[] head = body.get(0);
        int newX = head[0] + direction.dx;
        int newY = head[1] + direction.dy;

        body.add(0, new int[]{newX, newY});
        body.remove(body.size() - 1);
    }

    public void grow() {
        int[] tail = body.get(body.size() - 1);
        body.add(new int[]{tail[0], tail[1]});
    }

    public int[] getHead() {
        return body.get(0);
    }

    public List<int[]> getBody() {
        return new ArrayList<>(body);
    }

    public void setNextDirection(Direction direction) {
        if (isValidDirection(direction)) {
            nextDirection = direction;
        }
    }

    private boolean isValidDirection(Direction newDir) {
        return (direction.dx + newDir.dx) != 0 || (direction.dy + newDir.dy) != 0;
    }

    public boolean checkCollision(int width, int height) {
        int[] head = getHead();
        if (head[0] < 0 || head[0] >= width || head[1] < 0 || head[1] >= height) {
            return true;
        }

        for (int i = 1; i < body.size(); i++) {
            if (body.get(i)[0] == head[0] && body.get(i)[1] == head[1]) {
                return true;
            }
        }
        return false;
    }
}