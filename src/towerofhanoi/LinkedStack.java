// Virginia Tech Honor Code Pledge:
// Project 3 Fall 2024
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Aanchal Paranthaman (aanchalp)
package towerofhanoi;

import java.util.EmptyStackException;
import stack.StackInterface;

// -------------------------------------------------------------------------
/**
 * This class implements the given StackInterface<T> with linked nodes. The size
 * field and the size() method keeps track of how many objects are in the
 * LinkedStack. The front-end of the project will need this information from the
 * back-end.
 * 
 * @author aanchalp
 * @version Oct 15, 2024
 * @param <T>
 *            is the generic type for the Linked Stack
 */
public class LinkedStack<T>
    implements StackInterface<T>
{
    // ~ Fields ................................................................
    private int size;
    private Node topNode;

    // ~ Constructors ..........................................................
    /**
     * Initializes all the fields and sets size to 0 and topNode to null
     */
    public LinkedStack()
    {
        size = 0;
        topNode = null;
    }


    // ~Public Methods ........................................................
    // ----------------------------------------------------------
    /**
     * Clears the array
     */
    @Override
    public void clear()
    {
        while (!isEmpty())
        {
            pop();
        }

    }


    // ----------------------------------------------------------
    /**
     * Checks if the array is empty
     * 
     * @return boolean if the array is empty or not
     */
    @Override
    public boolean isEmpty()
    {
        return this.size == 0;
    }


    // ----------------------------------------------------------
    /**
     * Peek exists to show what’s on the top of the stack, without modifying the
     * stack in any way
     * 
     * @return the item at the top of the stack without removing it
     */
    @Override
    public T peek()
    {
        if (isEmpty())
        {
            throw new EmptyStackException();
        }
        return topNode.getData();
    }


    // ----------------------------------------------------------
    /**
     * Pop will throw an EmptyStackException if called on an empty stack.
     * 
     * @return the item at the top of the stack and removes it
     */
    @Override
    public T pop()
    {
        if (isEmpty())
        {
            throw new EmptyStackException();
        }
        T first = topNode.getData();
        topNode = topNode.getNextNode();
        size--;
        return first;
    }


    // ----------------------------------------------------------
    /**
     * Adds an item to the top of the stack
     */
    @Override
    public void push(T anEntry)
    {
        Node node = new Node(anEntry, topNode);
        topNode = node;
        size++;

    }


    /**
     * Returns the size of the array
     * 
     * @return size of the array
     */
    public int size()
    {
        return size;

    }


    /**
     * Returns the string representation of the stack. [] (if the linked stack
     * is empty) [bottom, item, ..., item, top] (if the linked stack contains
     * items)
     * 
     * @return the string representation of the stack.
     */
    @Override
    public String toString()
    {
        StringBuilder builder = new StringBuilder();
        builder.append("[");
        Node currentNode = topNode;
        while (currentNode != null)
        {
            builder.append(currentNode.getData());
            currentNode = currentNode.getNextNode();

            if (currentNode != null)
            {
                builder.append(", ");
            }

        }
        builder.append("]");
        return builder.toString();

    }

    // -------------------------------------------------------------------------
    /**
     * In the LinkedStack class, implements the inner private Node class at the
     * bottom of the class. These Nodes should be singly linked.
     * 
     * @author aanchalp
     * @version Oct 15, 2024
     */
    private class Node
    {
        // ~ Fields ....................................................
        private T data;
        private Node next;

        // ~ Constructors ..............................................
        /**
         * The constructor sets both its data and its nextNode fields
         * immediately upon creation
         * 
         * @param entry
         *            T holds the value of the data
         * @param node
         *            Node holds the value of the nextNode
         */
        public Node(T entry, Node node)
        {
            this(entry);
            this.setNextNode(node);
        }


        /**
         * The constructor sets both its data and its nextNode fields
         * immediately upon creation
         */
        public Node(T data)
        {
            this.data = data;
        }


        // ~Public Methods .............................................
        /**
         * This getter method gets the data
         * 
         * @return T returns the data
         */
        public T getData()
        {
            return data;

        }


        /**
         * This getter method gets the value of the next node
         * 
         * @return Node returns the next node
         */
        public Node getNextNode()
        {
            return next;

        }


        /**
         * This setter method sets the next node
         * 
         * @param node
         *            sets the node value
         */
        public void setNextNode(Node node)
        {
            this.next = node;

        }
    }

}
