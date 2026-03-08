package Assignment.Lab2;

public class MatrixSum {
    public static void main(String[] args) {

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int sum = 0;

        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                sum = sum + matrix[i][j];
            }
        }

        System.out.println("Sum of all elements: " + sum);
    }
}