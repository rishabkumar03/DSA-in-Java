import java.util.Arrays;

public class RowColsMatrix {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {5, 23, 54}, 
            {64, 66, 72}
        };
        
        System.out.println(Arrays.toString(search(arr, 66)));
    }

    static int[] search(int[][] matrix, int target) {
        int r = 0;
        int c = matrix.length - 1;

        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] == target) {
                return new int[]{r, c};
            }

            if (matrix[r][c] < target) {
                r++;
            } else {
                c--;
            }
        }

        return new int[]{-1, -1};
    }
}
