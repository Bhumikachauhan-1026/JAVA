import java.util.Scanner;
class RowSumTask implements Runnable {
    private int[] row;
    private int rowIndex;
    public RowSumTask(int[] row, int rowIndex) {
        this.row = row;
        this.rowIndex = rowIndex;
    }
    public void run() {
        int sum = 0;
        for (int val : row) {
            sum += val;
        }
        System.out.println("Sum of row " + rowIndex + " = " + sum);
    }
}
public class C6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows (m): ");
        int m = sc.nextInt();
        System.out.print("Enter number of columns (n): ");
        int n = sc.nextInt();
        int[][] matrix = new int[m][n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        Thread[] threads = new Thread[m];
        for (int i = 0; i < m; i++) {
            threads[i] = new Thread(new RowSumTask(matrix[i], i));
            threads[i].start();
        }
        for (int i = 0; i < m; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        sc.close();
    }
}
