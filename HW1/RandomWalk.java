/**
 * algs4.jar is available at http://algs4.cs.princeton.edu/code/algs4.jar
 * 
 * algs4.jar is not included in the repository because I'm not sure if including it breaks the bot examining my code.
 * 
 * To compile the program:
 * javac -cp "../../algs4.jar" RandomWalk.java
 * 
 * To run the program:
 * java -cp ".\;.\..\..\algs4.jar" RandomWalk <n>
 */

import edu.princeton.cs.algs4.*;

public class RandomWalk {

    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        StdDraw.setScale(-n - 0.5, n + 0.5);
        StdDraw.clear(StdDraw.GRAY);
        StdDraw.enableDoubleBuffering();

        int x = 0, y = 0;
        int steps = 0;

        int dir = 0;
        int segmentLen = 1;
        int progressed = 0;
        int repeatsAtLen = 0;

        while (Math.abs(x) < n && Math.abs(y) < n) {
            StdDraw.setPenColor(StdDraw.WHITE);
            StdDraw.filledSquare(x, y, 0.45);
            switch (dir) {
                case 0:
                    x++;
                    break;
                case 1:
                    y++;
                    break;
                case 2:
                    x--;
                    break;
                case 3:
                    y--;
                    break;
            }
            steps++;
            StdDraw.setPenColor(StdDraw.BLUE);
            StdDraw.filledSquare(x, y, 0.45);
            StdDraw.show();
            StdDraw.pause(40);

            progressed++;
            if (progressed == segmentLen) {
                dir = (dir + 1) % 4;
                progressed = 0;
                repeatsAtLen++;
                if (repeatsAtLen == 2) {
                    segmentLen++;
                    repeatsAtLen = 0;
                }
            }
        }
        StdOut.println("Total steps = " + steps);
    }

}
