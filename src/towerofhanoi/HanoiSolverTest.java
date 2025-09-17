// Virginia Tech Honor Code Pledge:
// Project 3 Fall 2024
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Aanchal Paranthaman (aanchalp)

package towerofhanoi;

// -------------------------------------------------------------------------
/**
 * This is the test class for the HanoiSolver class
 * 
 * @author aanchalp
 * @version Oct 22, 2024
 */
public class HanoiSolverTest
    extends student.TestCase
{
    // ~ Fields ................................................................
    private HanoiSolver hanoiSolver;

    // ~ Constructors ..........................................................

    /**
     * Initializes a HanoiSolver object with the number of disks as 0 for the
     * test method
     */
    public void setUp()
    {
        hanoiSolver = new HanoiSolver(3);
    }


    // ~Public Methods ........................................................
    /**
     * Tests for the disk method and if it returns the number of disks correctly
     */
    public void testDisks()
    {
        assertEquals(hanoiSolver.disks(), 3);
    }


    /**
     * Tests the towers based on their positions in the HanoiSolver
     */
    public void testGetTower()
    {
        Tower left = new Tower(Position.LEFT);
        Tower center = new Tower(Position.CENTER);
        Tower right = new Tower(Position.RIGHT);
        Tower centerDefault = new Tower(Position.CENTER);
        assertEquals(
            hanoiSolver.getTower(Position.LEFT).position(),
            left.position());
        assertEquals(
            hanoiSolver.getTower(Position.CENTER).position(),
            center.position());
        assertEquals(
            hanoiSolver.getTower(Position.RIGHT).position(),
            right.position());
        assertEquals(
            hanoiSolver.getTower(Position.DEFAULT).position(),
            centerDefault.position());
    }


    /**
     * Tests the string representation of the towers and their disks.
     */
    public void testToString()
    {
        hanoiSolver.getTower(Position.LEFT).push(new Disk(10));
        hanoiSolver.getTower(Position.CENTER).push(new Disk(5));
        hanoiSolver.getTower(Position.RIGHT).push(new Disk(2));
        assertEquals(hanoiSolver.toString(), "[10][5][2]");
    }


    /**
     * Tests the solve method by moving disks from the left tower to the right
     * tower.
     */
    public void testSolve()
    {
        Tower left = new Tower(Position.LEFT);
        Disk disk1 = new Disk(10);
        Disk disk2 = new Disk(5);
        Disk disk3 = new Disk(2);
        hanoiSolver.getTower(Position.LEFT).push(disk1);
        hanoiSolver.getTower(Position.LEFT).push(disk2);
        hanoiSolver.getTower(Position.LEFT).push(disk3);
        assertEquals(hanoiSolver.getTower(Position.LEFT).size(), 3);
        assertEquals(hanoiSolver.getTower(Position.RIGHT).size(), 0);
        hanoiSolver.solve();
        assertEquals(hanoiSolver.getTower(Position.LEFT).size(), 0);
        assertEquals(hanoiSolver.getTower(Position.RIGHT).size(), 3);
    }
}
