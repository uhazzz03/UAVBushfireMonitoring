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
 * Implementation of the HashTable class which is used to store and retreive the vertexes from the graph when required efficiently.
 */

//Relevant imports
import java.util.HashMap;
import java.util.Map;

public class DSAHashTable 
{
    private Map<String, Vertex> vertexTable;

    public DSAHashTable()
    {
        vertexTable = new HashMap<>();
    }

    public void addVertex(Vertex vertex)
    {
        vertexTable.put(vertex.getLabel(), vertex);
    }

    public Vertex getVertex(String label)
    {
        return vertexTable.get(label);
    }

    /*Inner class representing a vertex in the graph accordingly, not using the DSAGraphVertex class in order to avoid any collision when linking.*/
    private static class Vertex
    {
        private String label;

        public String getLabel()
        {
            return label;
        }
    }
}
