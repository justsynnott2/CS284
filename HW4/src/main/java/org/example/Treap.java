/*
Justin Synnott
I pledge my honor that I have abided by the Stevens Honor System
*/
package org.example;
import java.util.Random;
import java.util.Stack;

public class Treap<E extends Comparable<E>> {

    private static class Node<E>{

        public E data;
        public int priority;
        public Node<E> left;
        public Node<E> right;

        public Node(E data, int priority){
            if(data == null)
                throw new NullPointerException("Error: data is null");
            this.data = data;
            this.priority = priority;
            left = null;
            right = null;
        }

        /**
         * Performs a right rotation on node, making the left child the parent
         * of the node, making the node the right child of the new parent, and making the
         * parent's old right child, the node's left child
         * @return the new parent node
         */
        public Node<E> rotateRight(){
            if(data == null)
                throw new NullPointerException("Error: data is null");
            if(left == null && right == null)
                return this;
            Node<E> newRoot = this.left;
            Node<E> oldRight = newRoot.right;
            newRoot.right = this;
            this.left = oldRight;
            return newRoot;
        }

        /**
         * Performs a left rotation on node, making the right child the parent
         * of the node, making the node the left child of the new parent, and making the
         * parent's old left child, the node's right child
         * @return the new parent node
         */
        public Node<E> rotateLeft(){
            if(data == null)
                throw new NullPointerException("Error: data is null");
            if(left == null && right == null)
                return this;
            Node<E> newRoot = this.right;
            Node<E> oldLeft = newRoot.left;
            newRoot.left = this;
            this.right = oldLeft;
            return newRoot;
        }

    }

    private Random priorityGenerator;
    private Node<E> root;

    /**
     * Creates an empty treap
     */
    public Treap(){
        root = null;
        priorityGenerator = new Random();
    }

    /**
     * Creates an empty treap
     * @param seed: initializes priority generator with seed
     */
    public Treap(long seed){
        root = null;
        priorityGenerator = new Random(seed);
    }

    /**
     * Adds a new node to a treap with a given key and a
     * randomly generated priority
     * @param key: data of the node to be added
     * @return true if successful, false if a node with key already exists in the treap
     */
    public boolean add(E key){
        if(key == null)
            throw new NullPointerException("Error: key is null");
        int priority = Math.abs(priorityGenerator.nextInt());
        return add(key, priority);
    }

    /**
     * Adds a node to the treap with given key and priority
     * @param key: data of the node to be added
     * @param priority: priority of the node to be added
     * @return true if successful, false if a node with key already exists in the treap
     */
    public boolean add(E key, int priority){
        if(key == null || priority <= 0)
            throw new NullPointerException("Error: key is null or priority is not given as a positive integer");
        Node<E> toBeAdded = new Node(key, priority); //Node to be added
        //Base Case: If root is empty set the node as the root
        if(root == null){
            root = toBeAdded;
            return true;
        }
        /* BST: Create a node to reference the root and a new stack. Use the data value
        of the node to traverse to the bottom of the treap, while adding every node passed
        to the stack. Once a leaf is reached, add the new node according to BST rules. Call
        the reheap function. */
        Node<E> current = root;
        Stack<Node<E>> path = new Stack<>();
        while(current != null){
            path.push(current);
            int comparison = toBeAdded.data.compareTo(current.data);
            if(comparison < 0){                 //If toBeAdded's data is less than current's
                if(current.left == null){           //If current's left is null, add toBeAdded as the left
                    current.left = toBeAdded;
                    break;
                }
                current = current.left;             //If current has a left, set current as the left child
            }
            else if(comparison > 0){            //If toBeAdded's data is greater than current's
                if(current.right == null){          //If current's right is null, add toBeAdded as the right
                    current.right = toBeAdded;
                    break;
                }
                current = current.right;            //If current has a right, set current as the right child
            }
            else return false;                  //If current and toBeAdded share the same data value, return false
        }
        return reheap(toBeAdded, path);
    }

    /**
     * Converts a treap into a max heap while maintaining the properties
     * of a binary search tree
     * @param added: the node added to the treap
     * @param path: a stack containing the ancestry of the added node
     * @return always returns true
     */
    private boolean reheap(Node<E> added, Stack<Node<E>> path){
        /* Max Heap: Starting at the added node, traverse back up through
        the treap by comparing the priority of the added to the priorities
        of the nodes in the path stack. While traversing up, use rotations
        to maintain the structure of a binary search tree. Once the priority
        of an ancestor is greater than the added's priority, stop traversal*/
        Node<E> parent = path.peek();
        while(!path.isEmpty()){     //While ancestors remain
            parent = path.pop();    //Grabs most recent ancestor
            if(added.priority > parent.priority){   //If added has greater priority than current ancestor
                int comparison = added.data.compareTo(parent.data);
                if(comparison < 0)      //If added is the left child of the ancestor
                    parent = parent.rotateRight();
                else if(comparison > 0)     //If added is the right child of the ancestor
                    parent = parent.rotateLeft();
                if(!path.empty()){      //If ancestors still remain after removing one
                    if(parent.data.compareTo(path.peek().data) < 0)     //If ancestor is left child of its parent
                        path.peek().left = parent;      //Update the left child to be the rotation
                    else if(parent.data.compareTo(path.peek().data) > 0)    //If ancestor is right child of its parent
                        path.peek().right = parent;     //Update the right child to be the rotation
                }
            }
            else return true; //If added priority is less than an ancestor, stop and return true
        }
        root = parent;  //If added has a greater priority than all ancestors, it is now the root
        return true;
    }

    /**
     * Deletes the given key from the treap
     * @param key: the key to delete from the treap
     * @return true if successful, false if key does not exist in the treap
     */
    public boolean deleteKey(E key){
        /* Uses find(key) to determine if the given key exists in the
        treap. If it does, create two nodes that both reference the root
        and traverse current through the tree until the key is found. At the
        same time keep updating parent as the last current, or simply current's
        parent */
        if(!find(key))
            return false;
        Node<E> parent = root;
        Node<E> current = root;
        while(current.data != key){
            parent = current;
            if(current.data.compareTo(key) > 0)
                current = current.left;
            else current = current.right;
        }
        /* Special Condition for the node being found at the root.
        In this case, follow the same procedure as below but instead
        update the root */
        if(parent.equals(current)){
            if(current.left != null && current.right != null){
                if(current.left.priority > current.right.priority) {
                    root = childRotate(parent, current, "R");
                    parent = root;
                    current = parent.right;
                }
                else{
                    root = childRotate(parent, current, "L");
                    parent = root;
                    current = parent.left;
                }
            }
            else if(current.left != null)
                childRotate(parent, current, "R");
            else if(current.right != null)
                childRotate(parent, current, "L");
        }
        /* Loop until the node to be deleted becomes a leaf. While
        looping check the priorities of the left and right child and
        performs rotations accordingly (This is done in the childRotate method).
        Update the parent to the result of rotations to move down the tree */
        while(current.left != null || current.right != null){
            if(current.left != null && current.right != null){
                if(current.left.priority > current.right.priority)
                    childRotate(parent, current, "R");
                else parent = childRotate(parent, current, "L");
            }
            else if(current.left != null)
                parent = childRotate(parent, current, "R");
            else if(current.right != null)
                parent = childRotate(parent, current, "L");
        }
        /* At this point the current node is a leaf, so check what child
        it is and set that child as null to rid of the current node. It
         is now deleted. Return true */
        if(parent.data.compareTo(current.data) > 0)
            parent.left = null;
        else parent.right = null;
        return true;
    }

    /**
     * Performs either a left or right rotation on the child and updates its parents
     * pointer accordingly
     * @param parent: the parent of the child node
     * @param child: the node to be rotated
     * @param rotation: string denoting the direction of rotation ("L" or "R")
     * @return the node representing child after its been rotated, return null is never reached
     */
    private Node<E> childRotate(Node<E> parent, Node<E> child, String rotation){
        if(parent.equals(child)){
            if(rotation.equals("L")){
                return child.rotateLeft();
            }
            else{
                return child.rotateRight();
            }
        }
        else if(rotation.equals("L")){
            if(parent.data.compareTo(child.data) > 0){
                parent.left =  child.rotateLeft();
                return parent.left;
            }
            else{
                parent.right = child.rotateLeft();
                return parent.right;
            }
        }
        else if(rotation.equals("R")){
            if(parent.data.compareTo(child.data) > 0){
                parent.left =  child.rotateRight();
                return parent.left;
            }
            else {
                parent.right = child.rotateRight();
                return parent.right;
            }
        }
        return null;
    }

    /**
     * Traverses a treap starting at root and looks for a node with given key
     * @param root: the node to start the search at
     * @param key: the key being searched for
     * @return true if found, false if not
     */
    private boolean find(Node<E> root, E key){
        if(root == null || key == null)
            throw new NullPointerException("Error: root or key is null");
        while(root != null){
            if(root.data == key)
                return true;
            else if(key.compareTo(root.data) < 0)
                root = root.left;
            else if(key.compareTo(root.data) > 0)
                root = root.right;
        }
        return false;
    }

    /**
     * Traverses a treap starting at root and looks for a node with given key
     * Calls the find(Node<E> root, E key) with the treap root and given key
     * @param key: the key being searched for
     * @return true if found, false if not
     */
    public boolean find(E key){
        return find(root, key);
    }

    /**
     * Runs through the treap, storing the nodes in preorder
     * @return a string containing thr layout of the treap
     */
    @Override
    public String toString(){
        if(root == null)
            return null;
        preorder(root, 0);
        return print;
    }

     //A global string that is used by preorder to store the layout of the treap
    private String print = "";

    /**
     * Runs through the tree in a preorder fashion storing the current node's (element)
     * key and priority as a pair -> (key = ?, priority = ?)
     * @param element: a node in the treap
     * @param tabCount: count of the element's level (number of tabs needed in line)
     */
    private void preorder(Node<E> element, int tabCount){
        if(element != null) {
            for(int t = 0; t < tabCount; t++)
                print += "\t";
            print += "(key = " + element.data + ", priority = " + element.priority + ")\n";
            preorder(element.left, tabCount + 1);
            preorder(element.right, tabCount + 1);
            return;
        }
        for(int t = 0; t < tabCount; t++)
            print += "\t";
        print += "null\n";
    }

}
