// Virginia Tech Honor Code Pledge:
// Project 3 Fall 2024
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Aanchal Paranthaman (aanchalp)
package towerofhanoi;

// -------------------------------------------------------------------------
/**
 * This is the test class for the Disk class
 * 
 * @author aanchalp
 * @version Oct 20, 2024
 */
public class DiskTest
    extends student.TestCase
{
    // ~ Fields ................................................................
    private Disk disk;

    // ~ Constructors ..........................................................

    /**
     * Initializes a Disk object with a width of 0 for the test method
     */
    public void setUp()
    {
        disk = new Disk(0);
    }


    // ~Public Methods ........................................................
    /**
     * Tests whether for each condition of the Disk's and exception cases
     */
    public void testCompareTo()
    {
        Disk otherdisk = null;
        Exception thrown = null;
        try
        {
            disk.compareTo(otherdisk);
        }
        catch (Exception exception)
        {
            thrown = exception;
        }
        assertNotNull(thrown);
        assertTrue(thrown instanceof IllegalArgumentException);
        otherdisk = new Disk(5);
        assertEquals(disk.compareTo(otherdisk), -1);
        disk = new Disk(10);
        assertEquals(disk.compareTo(otherdisk), 1);
        disk = new Disk(5);
        assertEquals(disk.compareTo(otherdisk), 0);
    }


    /**
     * Tests if the disk width becomes a string representation
     */
    public void testToString()
    {
        disk = new Disk(5);
        assertEquals(disk.toString(), "5");
    }


    /**
     * Tests if the width of the Disk's are equals
     */
    public void testEquals()
    {
        assertTrue(disk.equals(disk));
        Object obj = new Object();
        assertFalse(disk.equals(obj));
        assertFalse(disk.equals(null));
        disk = new Disk(5);
        Disk otherdisk = new Disk(5);
        assertEquals(disk.equals(otherdisk), true);
        disk = new Disk(10);
        assertEquals(disk.equals(otherdisk), false);

    }

}
