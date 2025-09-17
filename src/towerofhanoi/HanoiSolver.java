// Virginia Tech Honor Code Pledge:
// Project 3 Fall 2024
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Aanchal Paranthaman (aanchalp)
package towerofhanoi;

import java.util.Observable;

// -------------------------------------------------------------------------
/**
 * The HanoiSolver represents a Tower of Hanoi puzzle. These puzzles vary in
 * regard to how many disks are used and there are always three towers named
 * left, center, and right.
 * 
 * @author aanchalp
 * @version Oct 20, 2024
 */
public class HanoiSolver
    extends Observable
{
    // ~ Fields ................................................................
    private Tower left;
    private Tower center;
    private int numDisks;
    private Tower right;

    // ~ Constructors ..........................................................
    /**
     * Creates the towers and sets its positions
     * 
     * @param numDisks
     *            the number of disks
     */
    public HanoiSolver(int numDisks)
    {
        left = new Tower(Position.LEFT);
        center = new Tower(Position.CENTER);
        right = new Tower(Position.RIGHT);
        this.numDisks = numDisks;
    }


    // ~Public Methods ........................................................
    /**
     * Returns the number of disks
     * 
     * @return numDisks the number of disks
     */
    public int disks()
    {
        return numDisks;
    }


    /**
     * Returns the specific position for the tower
     * 
     * @param pos
     *            the position of the Tower
     * @return the tower at the specific location
     */
    public Tower getTower(Position pos)
    {
        switch (pos)
        {
            case LEFT:
                return left;
            case CENTER:
                return center;
            case RIGHT:
                return right;
            default:
                return center;
        }
    }


    /**
     * Returns a string representation of the Towers in this format
     * “[10][20][30]"
     * 
     * @return the string representation of the Towers
     */
    public String toString()
    {
        return left.toString() + center.toString() + right.toString();
    }


    /**
     * Moves the disks from the source tower to the destination tower
     * 
     * @param source
     *            the tower where the disks start at
     * @param destination
     *            the end tower location for the disks
     */
    private void move(Tower source, Tower destination)
    {
        Disk disk = source.pop();
        destination.push(disk);
        setChanged();
        notifyObservers(destination.position());
    }


    /**
     * This moves the disks to the poles using recursion
     * 
     * @param currentDisks
     *            the current disk
     * @param startPole
     *            the starting tower where the disks are at
     * @param tempPole
     *            the middles tower in the window
     * @param endPole
     *            the pole where the disks end up
     */
    private void solveTowers(
        int currentDisks,
        Tower startPole,
        Tower tempPole,
        Tower endPole)
    {
        if (currentDisks == 1)

        {
            move(startPole, endPole);
        }

        else
        {
            solveTowers(currentDisks - 1, startPole, endPole, tempPole);
            move(startPole, endPole);
            solveTowers(currentDisks - 1, tempPole, startPole, endPole);
        }

    }


    /**
     * Calls solveTowers to recursively start the movements of the disks
     */
    public void solve()
    {
        solveTowers(numDisks, left, center, right);
    }
}
