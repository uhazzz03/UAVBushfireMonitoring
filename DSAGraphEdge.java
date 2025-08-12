/*
 * Author -> Uhass Jayaweera
 * Curtin ID -> 21150737
 */

/*
 * Data Structures & Algorithms (COMP 1002)
 * Final Assessment
 */ 

/*
 * Implementation of the Edge class of the Graph class (Named accordingly).
 */

public class DSAGraphEdge 
{
    //instance variables
    DSAGraphVertex endvertex;
    double weight;
    
    //constrcutor
    public DSAGraphEdge(DSAGraphVertex endvertex, double weight)
    {
        this.endvertex = endvertex;
        this.weight = weight;
    }
}
