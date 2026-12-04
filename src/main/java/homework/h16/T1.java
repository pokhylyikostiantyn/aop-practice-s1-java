package homework.h13;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class FloodFillTest {

    private final FloodFill solution = new FloodFill();

    @Test
    void shouldFillConnectedPixelsFromExample1() {
        int[][] image = {{1, 1, 1}, {1, 1, 0}, {1, 0, 1}};

        int[][] result = solution.floodFill(image, 1, 1, 2);

        assertThat(result).isDeepEqualTo(new int[][] {{2, 2, 2}, {2, 2, 0}, {2, 0, 1}});
    }

    @Test
    void shouldKeepImageWhenColorIsSameFromExample2() {
        int[][] image = {{0, 0, 0}, {0, 0, 0}};

        int[][] result = solution.floodFill(image, 0, 0, 0);

        assertThat(result).isDeepEqualTo(new int[][] {{0, 0, 0}, {0, 0, 0}});
    }

    @Test
    void shouldFillSinglePixel() {
        int[][] result = solution.floodFill(new int[][] {{0}}, 0, 0, 65535);

        assertThat(result).isDeepEqualTo(new int[][] {{65535}});
    }

    @Test
    void shouldFillWholeImageOfMaximumSizeFromLastCorner() {
        int[][] result = solution.floodFill(new int[50][50], 49, 49, 1);

        assertThat(result)
                .hasDimensions(50, 50)
                .allSatisfy(row -> assertThat(row).containsOnly(1));
    }

    @Test
    void shouldNotFillDiagonalPixels() {
        int[][] image = {{1, 0}, {0, 1}};

        int[][] result = solution.floodFill(image, 0, 0, 2);

        assertThat(result).isDeepEqualTo(new int[][] {{2, 0}, {0, 1}});
    }
}
