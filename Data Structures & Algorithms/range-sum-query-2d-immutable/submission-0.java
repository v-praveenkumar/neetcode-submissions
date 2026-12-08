
class NumMatrix {
    int[][] matrix;

    public void prefixMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (i == 0 && j == 0) {
                    continue;
                }
                else if (i == 0) {
                    matrix[i][j] += matrix[i][j - 1];
                }
                else if (j == 0) {
                    matrix[i][j] += matrix[i - 1][j];
                }
                else {
                    matrix[i][j] += matrix[i - 1][j]
                                  + matrix[i][j - 1]
                                  - matrix[i - 1][j - 1];
                }
            }
        }
    }

    public NumMatrix(int[][] matrix) {
        this.matrix = matrix;
        prefixMatrix(this.matrix);
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        int sum = matrix[row2][col2];

        if (row1 > 0) {
            sum -= matrix[row1 - 1][col2];
        }

        if (col1 > 0) {
            sum -= matrix[row2][col1 - 1];
        }

        if (row1 > 0 && col1 > 0) {
            sum += matrix[row1 - 1][col1 - 1];
        }

        return sum;
    }
}
