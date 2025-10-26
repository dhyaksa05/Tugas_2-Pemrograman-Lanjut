import java.util.Scanner;

public class EliminasiGauss {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah variabel: ");
        int n = sc.nextInt();

        double[][] matrix = new double[n][n + 1];

        System.out.println("\nMasukkan koefisien augmented matrix [A|b]:");
        System.out.println("(Format: a11 a12 ... a1n b1)");

        for (int i = 0; i < n; i++) {
            System.out.print("Baris " + (i + 1) + ": ");
            for (int j = 0; j <= n; j++) {
                matrix[i][j] = sc.nextDouble();
            }
        }

        System.out.println("\nMatriks awal:");
        printMatrix(matrix, n);

        // Eliminasi Gauss
        if (gaussElimination(matrix, n)) {
            System.out.println("\nMatriks setelah eliminasi:");
            printMatrix(matrix, n);

            // Substitusi mundur
            double[] solution = backSubstitution(matrix, n);

            System.out.println("\nSolusi:");
            for (int i = 0; i < n; i++) {
                System.out.printf("x%d = %.4f\n", (i + 1), solution[i]);
            }
        } else {
            System.out.println("\nSistem tidak memiliki solusi unik!");
        }

        sc.close();
    }

    // Metode Eliminasi Gauss
    public static boolean gaussElimination(double[][] matrix, int n) {
        for (int i = 0; i < n; i++) {
            // Cari pivot terbesar (partial pivoting)
            int maxRow = i;
            for (int k = i + 1; k < n; k++) {
                if (Math.abs(matrix[k][i]) > Math.abs(matrix[maxRow][i])) {
                    maxRow = k;
                }
            }

            // Tukar baris
            double[] temp = matrix[i];
            matrix[i] = matrix[maxRow];
            matrix[maxRow] = temp;

            // Cek apakah pivot adalah nol
            if (Math.abs(matrix[i][i]) < 1e-10) {
                return false;
            }

            // Eliminasi kolom di bawah pivot
            for (int k = i + 1; k < n; k++) {
                double factor = matrix[k][i] / matrix[i][i];
                for (int j = i; j <= n; j++) {
                    matrix[k][j] -= factor * matrix[i][j];
                }
            }
        }
        return true;
    }

    // Substitusi mundur
    public static double[] backSubstitution(double[][] matrix, int n) {
        double[] x = new double[n];

        for (int i = n - 1; i >= 0; i--) {
            x[i] = matrix[i][n];
            for (int j = i + 1; j < n; j++) {
                x[i] -= matrix[i][j] * x[j];
            }
            x[i] /= matrix[i][i];
        }

        return x;
    }

    // Cetak matriks
    public static void printMatrix(double[][] matrix, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n; j++) {
                System.out.printf("%8.2f ", matrix[i][j]);
                if (j == n - 1) System.out.print("| ");
            }
            System.out.println();
        }
    }
}