// Virginia Tech Honor Code Pledge:
// Project 3 Fall 2024
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Aanchal Paranthaman (aanchalp)
package towerofhanoi;

// -------------------------------------------------------------------------
/**
 * This is the test class for the Tower class
 * 
 * @author aanchalp
 * @version Oct 22, 2024
 */
public class TowerTest
    extends student.TestCase
{
    // ~ Fields ................................................................
    private Tower tower;

    // ~ Constructors ..........................................................

    /**
     * Initializes a Tower object with left as the position for the test method
     */
    public void setUp()
    {
        tower = new Tower(Position.LEFT);
    }


    // ~Public Methods ........................................................
    /**
     * Tests the position method to check if it accurately returns the position
     * of the tower
     */
    public void testPosition()
    {
        assertEquals(tower.position(), Position.LEFT);
    }


    /**
     * Test if a disk is added to the Tower and tests if it is either empty. It
     * also tests if the disk on top is smaller than the disk on top
     */
    public void testPush()
    {
        Disk disk = null;
        Exception thrown = null;
        try
        {
            tower.push(disk);
        }
        catch (Exception exception)
        {
            thrown = exception;

        }
        assertNotNull(thrown);
        assertTrue(thrown instanceof IllegalArgumentException);

        Disk disk1 = new Disk(3);
        tower.push(disk1);
        Disk disk2 = new Disk(19);

        Exception thrown1 = null;
        try
        {
            tower.push(disk2);
        }
        catch (Exception exception1)
        {
            thrown1 = exception1;

        }
        assertNotNull(thrown1);
        assertFalse(thrown instanceof IllegalStateException);
    }

}
