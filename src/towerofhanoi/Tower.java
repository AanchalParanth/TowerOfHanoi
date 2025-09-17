// Virginia Tech Honor Code Pledge:
// Project 3 Fall 2024
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Aanchal Paranthaman (aanchalp)
package towerofhanoi;

// -------------------------------------------------------------------------
/**
 * The Towers on which we store Disks function as stacks. It extends the
 * LinkedStack<Disk> that was just implemented, since Towers offer a unique
 * extension to a normal stack - they only allow smaller disks to be placed on
 * top of larger ones.
 * 
 * @author aanchalp
 * @version Oct 19, 2024
 */
public class Tower
    extends LinkedStack<Disk>
{
    // ~ Fields ................................................................
    private Position position;

    // ~ Constructors ..........................................................
    /**
     * This argument constructor creates a Tower at the specified position
     * 
     * @param position
     *            that contains the tower position
     */
    public Tower(Position position)
    {
        super();
        this.position = position;
    }


    // ~Public Methods ........................................................
    /**
     * This method returns the tower position
     * 
     * @return the tower position
     */
    public Position position()
    {
        return position;
    }


    /**
     * Adds a disk to the Tower and checks if it is either empty. It also checks
     * if the disk on top is smaller than the disk on top
     * 
     * @param disk
     *            takes a disk to check for the above mentioned conditions
     */
    @Override
    public void push(Disk disk)
    {
        if (disk == null)
        {
            throw new IllegalArgumentException();
        }
        if (isEmpty() || this.peek().compareTo(disk) > 0)
        {
            super.push(disk);
        }
        else
        {
            throw new IllegalStateException();
        }
    }

}
