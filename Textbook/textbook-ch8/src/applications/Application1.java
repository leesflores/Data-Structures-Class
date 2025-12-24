package applications;

import net.datastructures.BinaryTree;
import net.datastructures.LinkedBinaryTree;
import net.datastructures.Position;


// Question#1
// What is the output of Application1?
/*
data at root is 10
data at root is 10
data at left of root is 20
data at left of root is 20
data at right of root is 30
data at right of root is 30
data at root is 10
data at root is 10
data at left of root is 20
data at left of root is 20
data at right of root is 30
data at right of root is 30
 */


public class Application1 {
    public static void main(String[] args) {
        LinkedBinaryTree<Integer> lbt = new LinkedBinaryTree<>();

        // create this tree
        //       10
        //      /  \
        //     20  30
        //Position<Integer> myRoot = lbt.addRoot(10);
        //Position<Integer> leftOfRoot = lbt.addLeft(myRoot, 20);
        //Position<Integer> rightOfRoot = lbt.addRight(myRoot, 30);

        // Question#4
        // create this tree
        //       7
        //      /  \
        //     4   15
        Position<Integer> myRoot = lbt.addRoot(7);
        Position<Integer> leftOfRoot = lbt.addLeft(myRoot, 4);
        Position<Integer> rightOfRoot = lbt.addRight(myRoot, 15);

        // two ways to print the root
        System.out.println("data at root is " + lbt.root().getElement()); // using the root() method
        System.out.println("data at root is " + myRoot.getElement()); // using the Position we got from addRoot above

        // two ways to print left of root
        System.out.println("data at left of root is " + lbt.left(lbt.root()).getElement()); // using the root() and left() methods
        System.out.println("data at left of root is " + leftOfRoot.getElement()); // using the Position we got from addLeft above

        // two ways to print right of root
        System.out.println("data at right of root is " + lbt.right(lbt.root()).getElement()); // using the root() and right() methods
        System.out.println("data at right of root is " + rightOfRoot.getElement());       // using the Position we got from addRight above



        // BinaryTree actually has right, root, and left methods, so we could also read the tree
        // using a BinaryTree reference to our LinkedBinaryTree
        BinaryTree<Integer> bt = lbt;

        // two ways to print the root
        System.out.println("data at root is " + bt.root().getElement()); // using the root() method
        System.out.println("data at root is " + myRoot.getElement()); // using the Position we got from addRoot above

        // two ways to print left of root
        System.out.println("data at left of root is " + bt.left(bt.root()).getElement()); // using the root() and left() methods
        System.out.println("data at left of root is " + leftOfRoot.getElement()); // using the Position we got from addLeft above

        // two ways to print right of root
        System.out.println("data at right of root is " + bt.right(bt.root()).getElement()); // using the root() and right() methods
        System.out.println("data at right of root is " + rightOfRoot.getElement());       // using the Position we got from addRight above
    }
}
