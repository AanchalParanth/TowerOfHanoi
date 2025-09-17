// Virginia Tech Honor Code Pledge:
// Project 3 Fall 2024
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Aanchal Paranthaman (aanchalp)
package towerofhanoi;

import cs2.Shape;
import java.awt.Color;
import student.TestableRandom;

// -------------------------------------------------------------------------
/**
 * The Disk class extends Shape because Disks are rectangles of various widths.
 * Disk also implements the Comparable<Disk>interface to allow Disks to be
 * compared to one another.
 * 
 * @author aanchalp
 * @version Oct 13, 2024
 */
public class Disk
    extends Shape
    implements Comparable<Disk>
{
    // ~ Fields ................................................................

    // ~ Constructors ..........................................................
    /**
     * Creates a disks and sets it width and random color
     * 
     * @param width
     *            the width of the disk
     */
    public Disk(int width)
    {
        super(0, 0, width, PuzzleWindow.DISK_HEIGHT);
        TestableRandom random = new TestableRandom();
        int one = random.nextInt(256);
        int two = random.nextInt(256);
        int three = random.nextInt(256);
        Color color = new Color(one, two, three);
        setBackgroundColor(color);
    }


    // ~Public Methods ........................................................
    /**
     * This method compares the width of the Disk to another Disk
     * 
     * @param otherDisk
     *            takes an object to compare it to the disk
     * @return and integer depending on the different between the Disk's width
     */
    @Override
    public int compareTo(Disk otherDisk)
    {
        if (otherDisk == null)
        {
            throw new IllegalArgumentException();
        }
        if (this.getWidth() < otherDisk.getWidth())
        {
            return -1;
        }
        if (this.getWidth() > otherDisk.getWidth())
        {
            return 1;
        }
        return 0;

    }


    /**
     * Returns the string representation of the Disk's width
     * 
     * @return string representation of the Disk's width
     */
    public String toString()
    {
        int width = this.getWidth();
        return String.valueOf(width);

    }


    /**
     * Checks if the width of the Disk's are equals
     * 
     * @param obj
     *            takes an object to check if the disk is equal to it
     * @return true or false depending on if its equal or not
     */
    public boolean equals(Object obj)
    {
        if (obj == this)
        {
            return true;
        }

        if (obj == null)
        {
            return false;
        }

        if (this.getClass() != obj.getClass())
        {

            return false;
        }
        Disk other = (Disk)obj;
        return this.getWidth() == other.getWidth();
    }

}
