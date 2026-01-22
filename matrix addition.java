import java.util.Scanner;

public class MatrixAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of matrix (N): ");
        int N = sc.nextInt();

        int[][] A = new int[N][N];
        int[][] B = new int[N][N];
        int[][] sum = new int[N][N];

        System.out.println("Enter elements of Matrix A:");
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                A[i][j] = sc.nextInt();

        System.out.println("Enter elements of Matrix B:");
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                B[i][j] = sc.nextInt();

        // Adding both matrices
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                sum[i][j] = A[i][j] + B[i][j];

        // Display result
        System.out.println("Sum of the matrices:");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++)
                System.out.print(sum[i][j] + " ");
            System.out.println();
        }

        sc.close();
    }
}