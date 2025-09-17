// Virginia Tech Honor Code Pledge:
// Project 3 Fall 2024
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Aanchal Paranthaman (aanchalp)

package towerofhanoi;

import java.util.EmptyStackException;

// -------------------------------------------------------------------------
/**
 * This is the test class for the LinkedStack class
 * 
 * @author aanchalp
 * @version Oct 20, 2024
 */
public class LinkedStackTest
    extends student.TestCase
{
    // ~ Fields ................................................................
    private LinkedStack<String> stack;

    // ~ Constructors ..........................................................
    /**
     * The setUp initializes the field
     */
    public void setUp()
    {
        stack = new LinkedStack<String>();

    }


    // ~Public Methods ........................................................
    /**
     * Tests for clear()
     */
    public void testclear()
    {
        String hello = "hello";
        stack.push(hello);
        assertEquals(stack.size(), 1);
        stack.clear();
        assertEquals(stack.size(), 0);
    }


    /**
     * Tests for when the stack is empty and then adds a element in your stack
     * and test that stack is not empty anymore.
     */
    public void testIsEmpty()
    {
        assertTrue(stack.isEmpty());
        String hello = "hello";
        stack.push(hello);
        assertFalse(stack.isEmpty());

    }


    /**
     * Tests for when your peek() method is throwing EmptyStackException and add
     * an element in your stack and test that peek() method is returning that
     * element.
     */
    public void testPeek()
    {
        assertTrue(stack.isEmpty());
        Exception thrown = null;
        try
        {
            stack.peek();
        }
        catch (Exception exception)
        {
            thrown = exception;
        }
        String hello = "hello";
        stack.push(hello);
        assertFalse(stack.isEmpty());
        assertEquals(stack.peek(), "hello");
        assertNotNull(thrown);
        assertTrue(thrown instanceof EmptyStackException);

    }


    /**
     * Tests for when removes the element from stack and decreases the size of
     * the stack
     */
    public void testPop()
    {
        assertEquals(stack.size(), 0);
        String hello = "hello";
        stack.push(hello);
        stack.pop();
        assertEquals(stack.size(), 0);

        Exception thrown = null;
        try
        {
            stack.pop();
        }
        catch (Exception exception)
        {
            thrown = exception;
        }
        assertNotNull(thrown);
        assertTrue(thrown instanceof EmptyStackException);

    }


    /**
     * Tests for size()
     */
    public void testSize()
    {
        assertEquals(stack.size(), 0);
        String hello = "hello";
        stack.push(hello);
        assertEquals(stack.size(), 1);
    }


    /**
     * Tests for when add some elements in the stack and check the size of the
     * stack
     */
    public void testPush()
    {
        assertEquals(stack.size(), 0);
        String hello = "hello";
        stack.push(hello);
        assertEquals(stack.size(), 1);
        String hello101 = "hello101";
    }


    /**
     * test for toString
     */
    public void testToString()
    {
        String hello = "hello";
        stack.push(hello);
        String bye = "bye";
        stack.push(bye);
        assertEquals(stack.toString(), "[bye, hello]");
    }

}
