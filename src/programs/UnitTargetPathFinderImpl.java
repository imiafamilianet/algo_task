package programs;

import com.battle.heroes.army.Unit;
import com.battle.heroes.army.programs.Edge;
import com.battle.heroes.army.programs.UnitTargetPathFinder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

public class UnitTargetPathFinderImpl implements UnitTargetPathFinder {
    private static final int WIDTH = 27;
    private static final int HEIGHT = 21;
    private static final int[][] DIRECTIONS = {
            {-1, 0}, {1, 0}, {0, -1}, {0, 1},
            {-1, -1}, {-1, 1}, {1, -1}, {1, 1}
    };

    @Override
    public List<Edge> getTargetPath(Unit attackUnit, Unit targetUnit, List<Unit> existingUnitList) {
        if (attackUnit == null || targetUnit == null) {
            return Collections.emptyList();
        }

        int startX = attackUnit.getxCoordinate();
        int startY = attackUnit.getyCoordinate();
        int targetX = targetUnit.getxCoordinate();
        int targetY = targetUnit.getyCoordinate();

        boolean[][] blocked = new boolean[WIDTH][HEIGHT];
        if (existingUnitList != null) {
            for (Unit unit : existingUnitList) {
                if (unit != null && unit.isAlive() && unit != attackUnit && unit != targetUnit) {
                    int ux = unit.getxCoordinate();
                    int uy = unit.getyCoordinate();
                    if (isValid(ux, uy)) {
                        blocked[ux][uy] = true;
                    }
                }
            }
        }

        boolean[][] visited = new boolean[WIDTH][HEIGHT];
        Edge[][] parent = new Edge[WIDTH][HEIGHT];
        Queue<Edge> queue = new ArrayDeque<>();

        if (!isValid(startX, startY) || !isValid(targetX, targetY)) {
            return Collections.emptyList();
        }

        visited[startX][startY] = true;
        queue.add(new Edge(startX, startY));

        while (!queue.isEmpty()) {
            Edge current = queue.poll();
            int cx = current.getX();
            int cy = current.getY();

            if (cx == targetX && cy == targetY) {
                return buildPath(parent, startX, startY, targetX, targetY);
            }

            for (int[] dir : DIRECTIONS) {
                int nx = cx + dir[0];
                int ny = cy + dir[1];

                if (isValid(nx, ny) && !visited[nx][ny] && !blocked[nx][ny]) {
                    visited[nx][ny] = true;
                    parent[nx][ny] = current;
                    queue.add(new Edge(nx, ny));
                }
            }
        }

        return Collections.emptyList();
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT;
    }

    private List<Edge> buildPath(Edge[][] parent, int startX, int startY, int targetX, int targetY) {
        List<Edge> path = new ArrayList<>();
        int cx = targetX;
        int cy = targetY;

        while (cx != startX || cy != startY) {
            path.add(new Edge(cx, cy));
            Edge prev = parent[cx][cy];
            if (prev == null) {
                return Collections.emptyList();
            }
            cx = prev.getX();
            cy = prev.getY();
        }
        path.add(new Edge(startX, startY));
        Collections.reverse(path);
        return path;
    }
}
