public class SumOfDiagonals {
    public int sumofdiagonals(int[][] matrix) {
        int sumL = 0, sumR = 0;
        
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (i == j) {
                    sumL += matrix[i][j];
                }
                if (i + j == matrix.length - 1 && i != j) {
                    sumR += matrix[i][j];
                }
            }
        }
        return sumL+sumR;
    }
}