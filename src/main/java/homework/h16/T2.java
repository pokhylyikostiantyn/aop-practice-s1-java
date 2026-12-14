package homework.h16;

import java.util.Arrays;

// https://leetcode.com/problems/find-the-town-judge/description/
public class T2 {

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int original = image[sr][sc];
        if (original != color) {
            fill(image, sr, sc, original, color);
        }
        return image;
    }

    private void fill(int[][] image, int row, int col, int original, int color) {
        if (row < 0 || row >= image.length || col < 0 || col >= image[0].length) {
            return;
        }
        if (image[row][col] != original) {
            return;
        }
        image[row][col] = color;
        fill(image, row + 1, col, original, color);
        fill(image, row - 1, col, original, color);
        fill(image, row, col + 1, original, color);
        fill(image, row, col - 1, original, color);
    }

    public static void main(String[] args) {
        int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};
        int[][] result = new T1().floodFill(image, 1, 1, 2);
        System.out.println(Arrays.deepToString(result));
    }
}
