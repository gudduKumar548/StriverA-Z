import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter row size");
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        System.out.println("enter col size");
        int col = sc.nextInt();

        int[][] matrix = new int[row][col];
        // storing elements in matrix
        System.out.println("enter matrix elements");
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                matrix[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        // accessing matrix elements
        System.out.println("square matrix");
        System.out.println();
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(" " + matrix[i][j]);
            }
            System.out.println();
        }

        System.out.println("1. Sum of Diagonals");
        System.out.println("2. Interchange Diagonals");

        int choice = sc.nextInt();

        if (choice == 1) {
            SumOfDiagonals sd = new SumOfDiagonals();
            int result = sd.sumofdiagonals(matrix);
            System.out.println("sum of diagonal matrix: " + result);
        }
        else if (choice == 2) {
            Interchange_Diagonals id = new Interchange_Diagonals();
            id.swap_diagonals(matrix);

            System.out.println("After Interchanging Diagonals: ");

            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    System.out.print(matrix[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}