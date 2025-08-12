/*
 * Author -> Uhass Jayaweera
 * Curtin ID -> 21150737
 */

/*
 * Data Structures & Algorithms (COMP 1002)
 * Final Assessment
 */

/*
 * References -> DSAHeaps.java
 */

/*
 * Implementation of the unit test harness for DSAHeaps class.
 */

//Relevant imports
import java.io.*;

public class UnitTestDSAHeaps 
{
    //Main method
    public static void main(String[] args) throws IOException
    {
        //Variable declarations
        int iNumPassed = 0;
        int iNumTests = 0;

        //----------------------------------------------------------------

        System.out.println("\n\nTesting Normal Conditions for the DSAHeaps class.");
        System.out.println("====================================================================================\n");

        DSAHeaps heap = new DSAHeaps(10);

        //Test1 1: Create a empty heap
        try
        {
            iNumTests++;
            System.out.print("\nTesting creation of an empty heap (Normal constructor): ");
            boolean x1 = heap.isEmpty();
            if (x1 != true)
            {
                System.out.println("FAILED");
            }
            iNumPassed++;
            System.out.println("PASSED");
        }
        catch (Exception e)
        {
            System.out.println("FAILED");
        }

        //Test 2: Testing isEmpty()
        try
        {
            iNumTests++;
            System.out.print("\nTesting isEmpty() on an empty heap: ");
            boolean x4 = heap.isEmpty();
            if (x4 != true)
            {
                System.out.println("FAILED");
            }
            iNumPassed++;
            System.out.println("PASSED");
        }
        catch (Exception e)
        {
            System.out.println("FAILED");
        }

        //Test 3: Add elements into heap
        try
        {
            iNumTests++;
            System.out.print("\nTesting adding elements into heap: ");
            heap.add(4.3);
            heap.add(1.2);
            heap.add(6.3);
            heap.add(1.2);
            heap.add(6.1);
            boolean x2 = heap.isEmpty();
            if (x2 == true)
            {
                System.out.println("FAILED");
            }
            iNumPassed++;
            System.out.println("PASSED");
        }
        catch (Exception e)
        {
            System.out.println("FAILED");
        }

        //Test 4: Test isFull()
        try
        {
            iNumTests++;
            System.out.print("\nTesting isFull() on a full heap: ");
            heap.add(5.9);
            heap.add(1.8);
            heap.add(6.1);
            heap.add(3.2);
            heap.add(6.9);
            boolean x3 = heap.isFull();
            if (x3 != true)
            {
                System.out.println("FAILED");
            }
            iNumPassed++;
            System.out.println("PASSED");
        }
        catch (Exception e)
        {
            System.out.println("FAILED");
        }

        //Test 5: Test getMax()
        try
        {
            iNumTests++;
            System.out.print("\nTesting getMax() on the full heap: ");
            double maxvalue = heap.getMax();
            if (maxvalue != 6.9)
            {
                System.out.println("FAILED");
            }
            iNumPassed++;
            System.out.println("PASSED");
        }
        catch (Exception e)
        {
            System.out.println("FAILED");
        }

        //Print test summary
        System.out.print("\nNumber PASSED: " + iNumPassed + "/" + iNumTests);
        System.out.print(" -> " + (int)(double)iNumPassed/iNumTests*100 + "%\n\n");
    }
}
