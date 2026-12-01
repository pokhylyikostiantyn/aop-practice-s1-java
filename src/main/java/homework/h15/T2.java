package homework.h15;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class RangeSumOfBstTest {

    private final RangeSumOfBst solution = new RangeSumOfBst();

    @Test
    void shouldSumValuesForFirstExample() {
        TreeNode root = node(10,
                node(5, leaf(3), leaf(7)),
                node(15, null, leaf(18)));

        assertThat(solution.rangeSumBST(root, 7, 15)).isEqualTo(32);
    }

    @Test
    void shouldSumValuesForSecondExample() {
        TreeNode root = node(10,
                node(5, node(3, leaf(1), null), node(7, leaf(6), null)),
                node(15, leaf(13), leaf(18)));

        assertThat(solution.rangeSumBST(root, 6, 10)).isEqualTo(23);
    }

    @Test
    void shouldReturnZeroForEmptyTree() {
        assertThat(solution.rangeSumBST(null, 1, 10)).isZero();
    }

    @Test
    void shouldIncludeValueEqualToBothBounds() {
        assertThat(solution.rangeSumBST(leaf(5), 5, 5)).isEqualTo(5);
    }

    @Test
    void shouldReturnZeroWhenValueIsBelowRange() {
        assertThat(solution.rangeSumBST(leaf(5), 6, 10)).isZero();
    }

    @Test
    void shouldReturnZeroWhenValueIsAboveRange() {
        assertThat(solution.rangeSumBST(leaf(5), 1, 4)).isZero();
    }

    private static TreeNode leaf(int val) {
        return new TreeNode(val);
    }

    private static TreeNode node(int val, TreeNode left, TreeNode right) {
        return new TreeNode(val, left, right);
    }
}
