public class Interchange_Diagonals {
    public void swap_diagonals(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            int temp1 = matrix[i][i];
            for (int j = 0; j < matrix[i].length; j++) {
            
                if (i + j == matrix.length - 1) {
                    int temp = matrix[i][j];
                    matrix[i][j] = temp1;
                    matrix[i][i] = temp;
                }
            }
        }
        // for (int i = 0; i < matrix.length; i++) {
        // int temp = matrix[i][i];
        // matrix[i][i] = matrix[i][matrix.length - 1 - i];
        // matrix[i][matrix.length - 1 - i] = temp;
        // }
    }
}
