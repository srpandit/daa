import java.util.*;

public class NQueensFixedFirst {

    private static boolean solve(int n, int[] positions, int col) {
        if (col == n) return true;
        if (positions[col] != -1)
            return solve(n, positions, col + 1);

        for (int row = 0; row < n; row++) {
            if (isSafe(positions, col, row)) {
                positions[col] = row;
                if (solve(n, positions, col + 1)) return true;
                positions[col] = -1;
            }
        }
        return false;
    }

    private static boolean isSafe(int[] positions, int col, int row) {
        for (int c = 0; c < positions.length; c++) {
            int r = positions[c];
            if (r == -1) continue;
            if (r == row) return false;
            if (Math.abs(r - row) == Math.abs(c - col)) return false;
        }
        return true;
    }

    private static void printBoard(int n, int[] positions) {
        System.out.println("\nFinal N-Queens Matrix:");
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                System.out.print((positions[c] == r ? "Q " : ". "));
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter first queen row (1-based): ");
        int r = sc.nextInt();

        System.out.print("Enter first queen column (1-based): ");
        int c = sc.nextInt();

        int firstRow = r - 1;
        int firstCol = c - 1;

        int[] positions = new int[n];
        Arrays.fill(positions, -1);

        positions[firstCol] = firstRow;

        boolean solved = solve(n, positions, 0);

        if (!solved) {
            System.out.println("\nNo solution exists with first queen at (" + r + "," + c + ")");
        } else {
            printBoard(n, positions);
        }
    }
}
