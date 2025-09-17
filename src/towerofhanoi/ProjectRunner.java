// Virginia Tech Honor Code Pledge:
// Project 3 Fall 2024
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of those who
// do.
// -- Aanchal Paranthaman (aanchalp)
package towerofhanoi;

// -------------------------------------------------------------------------
/**
 * This class has the main method that checks if String array args length is
 * exactly one and then sets the disks integer to be the Integer parsed from the
 * args[0] location.
 * 
 * @author aanchalp
 * @version Oct 22, 2024
 */
public class ProjectRunner
{

    // ~ Fields ................................................................

    // ~ Constructors ..........................................................

    // ~Public Methods ........................................................
    /**
     * Create a new PuzzleWindow and pass it a new HanoiSolver which takes the
     * number of disks to use. If the String array args length is exactly one
     * this method sets the disks integer to be the Integer parsed from the
     * args[0] location.
     * 
     * @param args
     *            determines how many disks
     */
    public static void main(String[] args)
    {
        int disks = 5;
        HanoiSolver hanoiSolver = new HanoiSolver(disks);
        PuzzleWindow puzzleWindow = new PuzzleWindow(hanoiSolver);

        if (args.length == 1)
        {
            disks = Integer.parseInt(args[0]);
        }

    }

}
