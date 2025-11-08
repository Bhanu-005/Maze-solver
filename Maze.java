// class Maze {
//     static int N;

//     // Function to check if current position is safe
//     static boolean isSafe(int maze[][], int x, int y) {
//         return (x >= 0 && x < N && y >= 0 && y < N && maze[x][y] == 1);
//     }

//     // Main function to solve maze
//     static boolean solveMaze(int maze[][]) {
//         N = maze.length;
//         int sol[][] = new int[N][N];

//         if (!solveMazeUtil(maze, 0, 0, sol)) {
//             System.out.println("No solution found");
//             return false;
//         }

//         printSolution(sol);
//         return true;
//     }

//     // Recursive function for backtracking
//     static boolean solveMazeUtil(int maze[][], int x, int y, int sol[][]) {
//         // If destination is reached
//         if (x == N - 1 && y == N - 1 && maze[x][y] == 1) {
//             sol[x][y] = 1;
//             return true;
//         }

//         // Check if (x, y) is valid
//         if (isSafe(maze, x, y)) {
//             if (sol[x][y] == 1) // already visited
//                 return false;

//             // Mark the cell as part of solution path
//             sol[x][y] = 1;

//             // Move down
//             if (solveMazeUtil(maze, x + 1, y, sol)) return true;
//             // Move right
//             if (solveMazeUtil(maze, x, y + 1, sol)) return true;
//             // Move up
//             if (solveMazeUtil(maze, x - 1, y, sol)) return true;
//             // Move left
//             if (solveMazeUtil(maze, x, y - 1, sol)) return true;

//             // Backtrack
//             sol[x][y] = 0;
//             return false;
//         }
//         return false;
//     }

//     // Print solution path
//     static void printSolution(int sol[][]) {
//         System.out.println("Solution Path:");
//         for (int i = 0; i < N; i++) {
//             for (int j = 0; j < N; j++)
//                 System.out.print(sol[i][j] + " ");
//             System.out.println();
//         }
//     }

//     // Driver program
//     public static void main(String args[]) {
//         int maze[][] = {
//             {1, 0, 0, 0},
//             {1, 1, 0, 1},
//             {0, 1, 0, 0},
//             {1, 1, 1, 1}
//         };

//         solveMaze(maze);
//     }
// }


// import java.awt.*;
// import java.util.*;
// import javax.swing.*;

// public class Maze extends JPanel {
//    static int maze[][] = {
//     {1, 1, 1, 1, 1},
//     {0, 1, 0, 0, 1},
//     {1, 1, 0, 0, 1},
//     {1, 0, 0, 0, 1},
//     {1, 1, 1, 1, 1}
// };


//     static int n = maze.length;
//     static java.util.List<int[]> shortestPath = new ArrayList<>();
//     static int currentStep = 0;  // track animation step

//     // Directions: down, right, up, left
//     static int[] dx = {1, 0, -1, 0};
//     static int[] dy = {0, 1, 0, -1};

//     static class Cell {
//         int x, y, dist;
//         java.util.List<int[]> path;

//         Cell(int x, int y, int dist, java.util.List<int[]> path) {
//             this.x = x;
//             this.y = y;
//             this.dist = dist;
//             this.path = new ArrayList<>(path);
//             this.path.add(new int[]{x, y});
//         }
//     }

//     // BFS to find shortest path
//     static void findShortestPath() {
//         boolean[][] visited = new boolean[n][n];
//         Queue<Cell> q = new LinkedList<>();
//         q.add(new Cell(0, 0, 0, new ArrayList<>()));
//         visited[0][0] = true;

//         while (!q.isEmpty()) {
//             Cell curr = q.poll();

//             // Destination reached
//             if (curr.x == n - 1 && curr.y == n - 1) {
//                 shortestPath = curr.path;
//                 System.out.println("Shortest path length: " + (curr.dist + 1));
//                 for (int[] p : shortestPath) {
//                     System.out.print("(" + p[0] + "," + p[1] + ") ");
//                 }
//                 System.out.println();
//                 return;
//             }

//             // Explore 4 directions
//             for (int i = 0; i < 4; i++) {
//                 int newX = curr.x + dx[i];
//                 int newY = curr.y + dy[i];

//                 if (isSafe(newX, newY, visited)) {
//                     visited[newX][newY] = true;
//                     q.add(new Cell(newX, newY, curr.dist + 1, curr.path));
//                 }
//             }
//         }
//         System.out.println("No path found!");
//     }

//     static boolean isSafe(int x, int y, boolean[][] visited) {
//         return (x >= 0 && y >= 0 && x < n && y < n && maze[x][y] == 1 && !visited[x][y]);
//     }

//     // Drawing the maze
//     @Override
//     public void paintComponent(Graphics g) {
//         super.paintComponent(g);
//         int cellSize = 80; // cell size

//         // Draw maze
//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < n; j++) {
//                 if (maze[i][j] == 0) {
//                     g.setColor(Color.BLACK); // wall
//                 } else {
//                     g.setColor(Color.WHITE); // free space
//                 }
//                 g.fillRect(j * cellSize, i * cellSize, cellSize, cellSize);
//                 g.setColor(Color.GRAY);
//                 g.drawRect(j * cellSize, i * cellSize, cellSize, cellSize);
//             }
//         }

//         // Draw rat movement step by step
//         g.setColor(Color.GREEN);
//         for (int i = 0; i <= currentStep && i < shortestPath.size(); i++) {
//             int[] p = shortestPath.get(i);
//             g.fillOval(p[1] * cellSize + 20, p[0] * cellSize + 20, 40, 40); // circle as rat
//         }
//     }

//     public static void main(String[] args) {
//         findShortestPath();

//         JFrame frame = new JFrame("Maze Solver (Animated)");
//         Maze panel = new Maze();
//         frame.add(panel);
//         frame.setSize(n * 100, n * 100);
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         frame.setVisible(true);

//         // Animation timer (move every 500ms)
//         javax.swing.Timer timer = new javax.swing.Timer(500, e -> {
//             if (currentStep < shortestPath.size() - 1) {
//                 currentStep++;
//                 panel.repaint();
//             } else {
//                  ((javax.swing.Timer) e.getSource()).stop();  // stop when reached end
//             }
//         });
//         timer.start();
//     }
// }








import java.awt.*;
import java.util.*;
import javax.swing.*;

class Maze extends JPanel{
    static int N;
    static int[][] maze;
    static java.util.List<int[]> shortestPath = new ArrayList<>();
    static int currentStep = 0;

    // Function to check if current position is safe
    static boolean isSafe(int maze[][], int x, int y) {
        return (x >= 0 && x < N && y >= 0 && y < N && maze[x][y] == 1);
    }

    // Main function to solve maze using recursion (Backtracking)
    static boolean solveMaze(int mazeInput[][]) {
        N = mazeInput.length;
        maze = mazeInput;
        int sol[][] = new int[N][N];

        if (!solveMazeUtil(maze, 0, 0, sol)) {
            System.out.println("No solution found (Backtracking)");
            return false;
        }

        System.out.println("Backtracking Solution Path:");
        printSolution(sol);
        return true;
    }

    // Recursive function for backtracking
    static boolean solveMazeUtil(int maze[][], int x, int y, int sol[][]) {
        if (x == N - 1 && y == N - 1 && maze[x][y] == 1) {
            sol[x][y] = 1;
            return true;
        }

        if (isSafe(maze, x, y)) {
            if (sol[x][y] == 1) // already visited
                return false;

            sol[x][y] = 1;

            if (solveMazeUtil(maze, x + 1, y, sol)) return true;
            if (solveMazeUtil(maze, x, y + 1, sol)) return true;
            if (solveMazeUtil(maze, x - 1, y, sol)) return true;
            if (solveMazeUtil(maze, x, y - 1, sol)) return true;

            sol[x][y] = 0; // backtrack
            return false;
        }
        return false;
    }

    // Print solution path
    static void printSolution(int sol[][]) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++)
                System.out.print(sol[i][j] + " ");
            System.out.println();
        }
    }




    static void findShortestPath() {
        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};
        Queue<java.util.List<int[]>> q = new LinkedList<>();
        boolean[][] visited = new boolean[N][N];

        java.util.List<int[]> start = new ArrayList<>();
        start.add(new int[]{0,0});
        q.add(start);
        visited[0][0] = true;

        while (!q.isEmpty()) {
            java.util.List<int[]> path = q.poll();
            int[] last = path.get(path.size()-1);

            if (last[0] == N-1 && last[1] == N-1) {
                shortestPath = path;
                System.out.println("Shortest Path Length: " + (shortestPath.size()-1));
                return;
            }

            for (int[] d: dir) {
                int nx = last[0] + d[0];
                int ny = last[1] + d[1];
                if (nx >= 0 && ny >= 0 && nx < N && ny < N && maze[nx][ny] == 1 && !visited[nx][ny]) {
                    visited[nx][ny] = true;
                    java.util.List<int[]> newPath = new ArrayList<>(path);
                    newPath.add(new int[]{nx, ny});
                    q.add(newPath);
                }
            }
        }
    }

    // Drawing
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        int cellSize = 80;

        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (maze[i][j] == 0) g.setColor(Color.BLACK);
                else g.setColor(Color.WHITE);
                g.fillRect(j * cellSize, i * cellSize, cellSize, cellSize);
                g.setColor(Color.GRAY);
                g.drawRect(j * cellSize, i * cellSize, cellSize, cellSize);
            }
        }

        // Draw moving rat as circle on shortest path only
        g.setColor(Color.GREEN);
        for (int i = 0; i <= currentStep && i < shortestPath.size(); i++) {
            int[] p = shortestPath.get(i);
            g.fillOval(p[1]*cellSize+20, p[0]*cellSize+20, 40, 40);
        }
    }

    // Main
    public static void main(String[] args) {
        int mazeInput[][] = {   
    {1, 1, 1, 1, 1},
    {0, 1, 0, 0, 1},
    {1, 1, 0, 0, 1},
    {1, 0, 0, 0, 1},
     {1, 1, 1, 1, 1}
 };
        solveMaze(mazeInput);
        findShortestPath();

        JFrame frame = new JFrame("Maze Solver (Shortest Path)");
        Maze panel = new Maze();
        frame.add(panel);
        frame.setSize(N * 100, N * 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        javax.swing.Timer timer = new javax.swing.Timer(500, e -> {
            if (currentStep < shortestPath.size() - 1) {
                currentStep++;
                panel.repaint();
            } else {
                ((javax.swing.Timer)e.getSource()).stop();
                
            }
        });
        timer.start();
    }
}
