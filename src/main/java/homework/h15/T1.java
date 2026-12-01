package homework.h15;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class InvertBinaryTreeTest {

    private final InvertBinaryTree solution = new InvertBinaryTree();

    @Test
    void shouldInvertFullTree() {
        TreeNode root = node(4,
                node(2, leaf(1), leaf(3)),
                node(7, leaf(6), leaf(9)));
        TreeNode expected = node(4,
                node(7, leaf(9), leaf(6)),
                node(2, leaf(3), leaf(1)));

        TreeNode actual = solution.invertTree(root);

        assertThat(actual).usingRecursiveComparison().isEqualTo(expected);
    }

    @Test
    void shouldInvertTreeWithThreeNodes() {
        TreeNode root = node(2, leaf(1), leaf(3));
        TreeNode expected = node(2, leaf(3), leaf(1));

        TreeNode actual = solution.invertTree(root);

        assertThat(actual).usingRecursiveComparison().isEqualTo(expected);
    }

    @Test
    void shouldReturnNullForEmptyTree() {
        assertThat(solution.invertTree(null)).isNull();
    }

    @Test
    void shouldKeepSingleNode() {
        TreeNode actual = solution.invertTree(leaf(-100));

        assertThat(actual).usingRecursiveComparison().isEqualTo(leaf(-100));
    }

    @Test
    void shouldMoveOnlyChildToOtherSide() {
        TreeNode root = node(-100, leaf(100), null);
        TreeNode expected = node(-100, null, leaf(100));

        TreeNode actual = solution.invertTree(root);

        assertThat(actual).usingRecursiveComparison().isEqualTo(expected);
    }

    @Test
    void shouldInvertChainOfHundredNodes() {
        TreeNode root = null;
        for (int i = 0; i < 100; i++) {
            root = node(i, root, null);
        }

        TreeNode current = solution.invertTree(root);

        for (int i = 99; i >= 0; i--) {
            assertThat(current.val).isEqualTo(i);
            assertThat(current.left).isNull();
            current = current.right;
        }
        assertThat(current).isNull();
    }

    private static TreeNode leaf(int val) {
        return new TreeNode(val);
    }

    private static TreeNode node(int val, TreeNode left, TreeNode right) {
        return new TreeNode(val, left, right);
    }
}