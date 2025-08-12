/*
 * Author -> Uhass Jayaweera
 * Curtin ID -> 21150737
 */

/*
 * Data Structures & Algorithms (COMP 1002)
 * Final Assessment
 */

/*
 * Implementation of Vertex class for the Graph class (Named accordingly).
 */ 

public class DSAGraphVertex 
{
    //instance variables
    char label;
    DSAGraphEdge[] edge;
    int edgecount;
    double risks;   
    
    //comstructor
    public DSAGraphVertex(char label)
    {
        this.label = label;
        edge = new DSAGraphEdge[10];
        edgecount = 0;
        risks = 0.0;
    }

    public void addEdge(DSAGraphEdge edge1)             //adds and edge to the vertex taking a DSAGraphEdge object edge1 as the parameter
    {
        edge[edgecount++] = edge1;                      //edge1 added to the 'edge' array at the 'edgecount' index and incremented by 1
    }

    public char getLabel()                              //returns the label of the vertex
    {
        return label;
    }
}
