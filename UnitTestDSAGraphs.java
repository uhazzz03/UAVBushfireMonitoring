/*
 * Author -> Uhass Jayaweera
 * Curtin ID -> 21150737
 */

/*
* Data Structures & Algorithms (COMP 1002)
* Final Assessment
*/

/*
 * References -> DSAGraph.java
 */

/*
 * Implementation of the unit test harness for the DSAGraphs class.
 */

//Relevant imports
import java.io.*;

public class UnitTestDSAGraphs 
{
    //Main method
    public static void main(String[] args) throws IOException
    {
        //Variable declarations
        int iNumPassed = 0;
        int iNumTests = 0;

        //----------------------------------------------------------------

        System.out.println("\n\nTesting Normal Conditions for the DSAGraph class using the location.txt file.");
        System.out.println("====================================================================================\n");

        BufferedReader buffRdr = new BufferedReader(new FileReader("location.txt"));
        String line = buffRdr.readLine();
        String[] data = line.split(" ");
        int verticescount = Integer.parseInt(data[0]);
        int edgescount = Integer.parseInt(data[1]);

        //Graph object
        DSAGraph Graph = new DSAGraph(verticescount, edgescount);

        for (int i = 0; i < edgescount; i++)
        {
            line = buffRdr.readLine();
            data = line.split(" ");
            char start = data[0].charAt(0);
            char end = data[1].charAt(0);
            double weight = Double.parseDouble(data[2]);
            Graph.addEdge(start, end, weight);
        }

        buffRdr.close();


        //Test 1: Display the graph
        try 
        {
            iNumTests++;
            Graph.DisplayAdjacencyList();
            System.out.print("\nTesting creation of the Graph using Display method: ");
            if (verticescount != 10)
            {
                throw new IllegalArgumentException("Display error !!!!");
            }
            iNumPassed++;
            System.out.println("\nPASSED");
        } catch (Exception e) 
        {
            System.out.println("FAILED");
        }
        
        //Test2: Remove Vertex
        try
        {
            iNumTests++;
            System.out.print("\nTesting removal of vertex from the graph: ");
            char removevertex = 'A';
            Graph.removeVertex(removevertex);
            int verindex = Graph.getVertexIndex(removevertex);
            if (verindex != -1)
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

        //Test3: Add a vertex
        try
        {
            iNumTests++;
            System.out.print("\nTesting additon of vertex from the graph: ");
            char addvertex = 'A';
            char presentvertex = 'E';
            double weight = 2.1;
            Graph.addVertex(addvertex, presentvertex, weight);
            int verindex = Graph.getVertexIndex(addvertex);
            if (verindex != 9)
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

        //Test4: Search for a vertex
        try
        {
            iNumTests++;
            System.out.print("\nTesting seraching of vertex from the graph: ");
            char searchvertex = 'A';
            int searchindex = Graph.getVertexIndex(searchvertex);
            if (searchindex != 9)
            {
                System.out.println("FAILED");
            }
            iNumPassed++;
            System.out.println("\nPASSED");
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
