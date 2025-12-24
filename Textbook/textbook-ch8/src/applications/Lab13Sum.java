package applications;

import net.datastructures.BinaryTree;
import net.datastructures.LinkedBinaryTree;
import net.datastructures.Position;

import java.util.Objects;

public class Lab13Sum {
    private static void check(int expected, int actual) throws Exception {
       if (expected != actual) throw new Exception("expected="+expected+" actual="+actual);
    }

    private static <E> void check(Position<E> expected, Position<E> actual) throws Exception {
        if (expected != actual) throw new Exception("expected="+expected+" actual="+actual);
    }

    public static void main(String[] args) throws Exception {

        //Testing sumOfLeaves
        {
            LinkedBinaryTree<Integer> lbt = new LinkedBinaryTree<>();

            // create this tree incrementally
            //       10
            //      /   \
            //     20   30
            //    /     / \
            //  40     60  70
            //              \
            //               80
            Position<Integer> myRoot = lbt.addRoot(10);
            check(10, sumOfLeaves(lbt));

            Position<Integer> L = lbt.addLeft(myRoot, 20);
            check(20, sumOfLeaves(lbt));

            Position<Integer> R = lbt.addRight(myRoot, 30);
            check(50, sumOfLeaves(lbt));

            Position<Integer> RR = lbt.addRight(R, 70);
            check(90, sumOfLeaves(lbt));

            lbt.addLeft(R, 60);
            check(150, sumOfLeaves(lbt));

            lbt.addRight(RR, 80);
            check(160, sumOfLeaves(lbt));

            lbt.addLeft(L, 40);
            check(180, sumOfLeaves(lbt));

            System.out.println("Passed all tests for Problem 1");
        }

        //Problem#3 Testing sumOfLeaves
        {
            LinkedBinaryTree<Integer> lbt = new LinkedBinaryTree<>();

            // create this tree incrementally
            //        3
            //      /   \
            //     2     1
            //    / \   / \
            //   7   0  4  5
            //              \
            //               8
            Position<Integer> myRoot = lbt.addRoot(3);
            check(3, sumOfLeaves(lbt));

            Position<Integer> L = lbt.addLeft(myRoot, 2);
            check(2, sumOfLeaves(lbt));

            Position<Integer> R = lbt.addRight(myRoot, 1);
            check(3, sumOfLeaves(lbt));

            Position<Integer> RR = lbt.addRight(R, 5);
            check(7, sumOfLeaves(lbt));

            lbt.addLeft(R, 4);
            check(11, sumOfLeaves(lbt));

            lbt.addRight(RR, 8);
            check(14, sumOfLeaves(lbt));

            lbt.addLeft(L, 7);
            check(19, sumOfLeaves(lbt));

            lbt.addRight(L, 0);
            check(19, sumOfLeaves(lbt));

            System.out.println("Passed all tests for Problem 1");
        }

        //Testing maximumPosition
        {
            LinkedBinaryTree<Integer> lbt = new LinkedBinaryTree<>();

            // create this tree incrementally
            //       10
            //      /   \
            //     0     30
            //    / \   / \
            //  25  35 20  40
            // /
            // 70
            Position<Integer> myRoot = lbt.addRoot(10);
            check(myRoot, maximumPosition(lbt));

            Position<Integer> L = lbt.addLeft(myRoot, 0);
            check(myRoot, maximumPosition(lbt));

            Position<Integer> R = lbt.addRight(myRoot, 30);
            check(R, maximumPosition(lbt));

            Position<Integer> RR = lbt.addRight(R, 40);
            check(RR, maximumPosition(lbt));

            lbt.addLeft(R, 35);
            check(RR, maximumPosition(lbt));

            Position<Integer> LL = lbt.addLeft(L, 25);
            check(RR, maximumPosition(lbt));

            Position<Integer> LLL = lbt.addLeft(LL, 70);
            check(LLL, maximumPosition(lbt));

            System.out.println("Passed all tests for Problem 2");
        }

        //Problem#3 Testing maximumPosition
        {
            LinkedBinaryTree<Integer> lbt = new LinkedBinaryTree<>();

            // create this tree incrementally
            //        3
            //      /   \
            //     2     1
            //    / \   / \
            //   7   0  4  5
            //              \
            //               8
            Position<Integer> myRoot = lbt.addRoot(3);
            check(3, maximumPosition(lbt).getElement());

            Position<Integer> L = lbt.addLeft(myRoot, 2);
            check(3, maximumPosition(lbt).getElement());

            Position<Integer> R = lbt.addRight(myRoot, 1);
            check(3, maximumPosition(lbt).getElement());

            Position<Integer> RR = lbt.addRight(R, 5);
            check(5, maximumPosition(lbt).getElement());

            lbt.addLeft(R, 4);
            check(5, maximumPosition(lbt).getElement());

            lbt.addRight(RR, 8);
            check(8, maximumPosition(lbt).getElement());

            lbt.addLeft(L, 7);
            check(8, maximumPosition(lbt).getElement());

            lbt.addRight(L, 0);
            check(8, maximumPosition(lbt).getElement());

            System.out.println("Passed all tests for Problem 2");
        }
    }

    // An example of a recursive function on a BinaryTree
    // Return the sum of all the elements in tree
    public static int sum(BinaryTree<Integer> tree) {
        if (tree.isEmpty()) return 0;
        else return sumHelper(tree, tree.root());
    }

    // helper function for sum, where the actual recursion happens
    private static int sumHelper(BinaryTree<Integer> tree, Position<Integer> p) {
        if (p == null) {
            return 0;
        } else {
            int s = p.getElement();
            s += sumHelper(tree, tree.left(p));
            s += sumHelper(tree, tree.right(p));
            return s;
        }
    }

    // Problem 1
    // Return the sum of only the leaves of the tree
    // Requirement: use recursion
    // HINT: you'll need a helper function. Why?
    public static int sumOfLeaves(BinaryTree<Integer> tree) {
        return sumHelper2(tree, tree.root());
    }

    private static int sumHelper2(BinaryTree<Integer> tree, Position<Integer> p) {
        if (p == null) {
            return 0;
        } else if (tree.numChildren(p) == 0){
            return p.getElement();
        } else {
            return sumHelper2(tree, tree.left(p)) + sumHelper2(tree, tree.right(p));
        }
    }



    // Problem 2
    // Return the Position which has the largest element of all Positions in the tree
    // Requirement: use recursion
    // HINT: you'll need a helper function. Why?
    public static Position<Integer> maximumPosition(BinaryTree<Integer> tree) {
        return maxHelper(tree, tree.root(), tree.root());
    }

    private static Position<Integer> maxHelper(BinaryTree<Integer> tree, Position<Integer> p, Position<Integer> max) {
        if (tree.left(p) != null) { max = maxHelper(tree, tree.left(p), max); }
        if (tree.right(p) != null) { max = maxHelper(tree, tree.right(p), max); }
        if (p.getElement() > max.getElement()) {
            max = p;
        }
        return max;
    }
}
