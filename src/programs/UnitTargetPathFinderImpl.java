package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.Collections;

import java.util.List;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {
    private static final int WIDTH = 27;
    private static final int HEIGHT = 21;

    private static final int[][] DIRECTIONS = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1},
            {-1, -1}, {-1, 1}, {1, -1}, {1, 1}
    };

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        boolean[][] blocked = new boolean[WIDTH][HEIGHT];

        for (Unit unit : existingUnitList) {
            if (unit.isAlive() && unit != attackUnit && unit != targetUnit) {
                int x = unit.getxCoordinate();
                int y = unit.getyCoordinate();

                if (x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT) {
                    blocked[x][y] = true;
                }
            }
        }

        int startX = attackUnit.getxCoordinate();
        int startY = attackUnit.getyCoordinate();
        int targetX = targetUnit.getxCoordinate();
        int targetY = targetUnit.getyCoordinate();

        if (startX < 0 || startX >= WIDTH || startY < 0 || startY >= HEIGHT
                || targetX < 0 || targetX >= WIDTH || targetY < 0 || targetY >= HEIGHT) {
            return new ArrayList<>();
        }

        Queue<Edge> queue = new ArrayDeque<>();
        boolean[][] visited = new boolean[WIDTH][HEIGHT];
        Edge[][] previous = new Edge[WIDTH][HEIGHT];

        queue.add(new Edge(startX, startY));
        visited[startX][startY] = true;

        while (!queue.isEmpty() && !visited[targetX][targetY]) {
            Edge current = queue.poll();
            int currentX = current.getX();
            int currentY = current.getY();

            for (int[] direction : DIRECTIONS) {
                int nextX = currentX + direction[0];
                int nextY = currentY + direction[1];

                if (nextX >= 0 && nextX < WIDTH
                        && nextY >= 0 && nextY < HEIGHT
                        && !blocked[nextX][nextY]
                        && !visited[nextX][nextY]) {
                    visited[nextX][nextY] = true;
                    previous[nextX][nextY] = current;
                    queue.add(new Edge(nextX, nextY));
                }
            }
        }

        if (!visited[targetX][targetY]) {
            return new ArrayList<>();
        }
        List<Edge> path = new ArrayList<>();
        Edge current = new Edge(targetX, targetY);

        while (current != null) {
            path.add(current);

            if (current.getX() == startX && current.getY() == startY) {
                break;
            }

            current = previous[current.getX()][current.getY()];
        }

        Collections.reverse(path);
        return path;
    }
}
