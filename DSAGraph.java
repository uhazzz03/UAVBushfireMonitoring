/*
 * Author -> Uhass Jayaweera
 * Curtin ID -> 21150737
 */

/*
 * Data Structures & Algorithms (COMP 1002)
 * Final Assessment
 */

/*
 * Refernces -> DSAGraphEdge.java
 *           -> DSAGraphVertex.java
 */

/*
 * Implementation of the Graph class and the methods used accordingly along with additional methods required for the assessment.
 */

//Relevant imports
//Necessary input and output operations
import java.io.BufferedReader;
//file reading
import java.io.FileReader;
//exception handling
import java.io.IOException;
//array mainpulation
import java.util.Arrays;


public class DSAGraph 
{
    //Instance variables to store no. of vertices and egdes in the graph
    int vertexcount;        //No of vertexes
    int edgescount;         //No of edges

    DSAGraphVertex[] vertices;              //an array of DSAGraphVertex objects to store the vertices of the graph
    DSAGraphEdge[][] AdjacencyList;         //a 2D array of DSAGraphEdge objects to represnet the adjacency matrix of the graph

    //Constrcutor
    public DSAGraph(int vertexcount, int edgescount)
    {
        this.vertexcount = vertexcount;
        this.edgescount = edgescount;

        vertices = new DSAGraphVertex[vertexcount];
        for (int i = 0; i < vertexcount; i++)
        {
            // Initializes the instance variables and creates the vertex objects using the characters 'A' to 'A' + vertexcount - 1
            vertices[i] = new DSAGraphVertex((char) ('A' + i));
        }
        //Initializes the adjacency matrix as a 2D array of DSAGraphEdge
        this.AdjacencyList = new DSAGraphEdge[vertexcount][vertexcount];
    }


    /**************** Accessors **************/
    
    //getVertex()
    public DSAGraphVertex getVertex(char label)         //Returns DSAGraphVertex associated with the given label accordingly
    {
        for (int i = 0; i < vertexcount; i++)           //Iterates through the vertices array until, label matches the required label of the vertex accordingly
        {
            if (vertices[i].label == label)
            {
                return vertices[i];
            }
        }

        //If match is found vertex is returned, if no matched vertex is found returns null
        return null;
    }

    //getIndex()
    public int getIndex(char presentvertex)             //Returns the index of the vertex with the required label accordingly
    {
        for (int i = 0; i < vertexcount; i++)           //Iterates through the vertices array until, label matches the required label of the vertex accordingly
        {
            if (vertices[i].label == presentvertex)
            {
                return i;
            }
        }

        //If match is found returns the index, else returns -1
        return -1;
    }

    //getVertexIndex()
    public int getVertexIndex(char label)               //Returns the index of the vertex with the required label accordingly like above but has more clarity in code
    {
        for (int i = 0; i < vertexcount; i++)           //Iterates through the vertices array until, label matches the required label of the vertex accordingly
        {
            if (vertices[i].label == label)
            {
                return i;
            }
        }

        //If match is found returns the index, else returns -1
        return -1;
    }


    /**************** Mutators **************/

    //addEdge()
    public void addEdge(char startv, char endv, double weight)                  //add anedge between 2 vetrices in the graph when required parameters are given
    {
        //Retrieves the DSAGraphVertex objects for the required start and end vertexes using the getVertex() method
        DSAGraphVertex startver = getVertex(startv);
        DSAGraphVertex endver = getVertex(endv);
        
        //Created an edge which represnets the edge from the startver vertex and endver vertex and vice versa using the addEdge() method
        DSAGraphEdge newedge = new DSAGraphEdge(endver, weight);
        DSAGraphEdge prevedge = new DSAGraphEdge(startver, weight);

        //Edges are added to their respective vertices using the addEdge() method
        startver.addEdge(newedge);
        endver.addEdge(prevedge);
    }

    //addVertex()
    public void addVertex(char label, char presentvertex, double weight)                    //Adds a new vertex to the graph when the new veterx and exisiting vertex to connect to labels are taken with teh weight of the edge between them as parameters
    {
        if (vertexcount == vertices.length)                                                 //Checks whther the graph is full comparing with the no. of vertexs and vertices array length
        {
            System.out.println("Graph is FULL !!!!\nCannot add vertex !!!!");
            return;
        }

        //Retrives existing vertex index
        int presentIndex = getIndex(presentvertex);
        
        //Checks whether the vertex actually exists or not
        if (presentIndex == -1)
        {
            System.out.println("Present vertex doesn't exist !!!!\nCannot add vertex !!!!");
            return;
        }

        //Creates a new DSAGraphVertex object 'insertvertex'(witbh required label) and adds it to the vertices array
        DSAGraphVertex insertvertex = new DSAGraphVertex(label);
        vertices[vertexcount] = insertvertex;

        //Retreives the exisiting vertex and adds an edge between it and the new vertex both ways using addEdge() method accordingly
        DSAGraphVertex existingvertex = vertices[presentIndex];
        existingvertex.addEdge(new DSAGraphEdge(insertvertex, weight));
        insertvertex.addEdge(new DSAGraphEdge(existingvertex, weight));

        //Upon successful creation of the vertex, the vetexcount is incremented.
        vertexcount++;

        System.out.println("Vertex has been added acccordingly !!!!");
    }

    //remove()
    public void removeVertex(char label)                                    //Removes an vertex when the required label is given as a paramter
    {
        int verindex = getVertexIndex(label);

        //Checks whther the vertex exists
        if (verindex == -1)
        {
            System.out.println("Vertex doesn't exist !!!!");
            return;
        }

        //shifts the elemnets in vertices array to the left starting from the index of the vertex to be removed
        for (int i = verindex; i < (vertexcount - 1); i++)
        {
            vertices[i] = vertices[i + 1];
        }

        //iterates through all the vertices and edges to find any edges connecting to the removed vertex
        for (int i = 0; i < vertexcount; i++)
        {
            DSAGraphVertex vertex = vertices[i];
            for (int j = 0; j < vertex.edgecount; j++)
            {
                //if an edge is found connecting to the removed vertex, the edge is replaced with the last edge in the list
                if (vertex.edge[j].endvertex.label == label)
                {
                    vertex.edge[j] = vertex.edge[vertex.edgecount - 1];
                    //decrement edgecount accordingly
                    vertex.edgecount--;
                    break;
                }
            }
        }
        //decrements vertexcount accordingly
        vertexcount--;
        System.out.println("Vertex has been removed !!!!");
    }

    //serachforvertex()
    public void searchforvertex(char label)                                     //Searches for a vertex in the graph when the label is given as parameter when called in other methods accordingly
    {
        int vertexindex = getVertexIndex(label);                                //Retrieves the index 
        
        //Checks whether the vertex exists or not
        if (vertexindex == -1)
        {
            System.out.println("Vertex doesn't exist !!!!");
        }
        else
        {
            System.out.println("Vertex present at index: " + vertexindex);
        }
    }

    //DisplayAdjacencyList()
    public void DisplayAdjacencyList()                                          //Displays the adjacency list representation of the graph
    {
        //iterates through each vertex in the graph through the vertices array
        for (int i = 0; i < vertexcount; i++)
        {
            DSAGraphVertex vertex = vertices[i];
            System.out.print(vertex.label + " -> ");
            //prints the vertex label with the adjacent vertices along withs its requires edges accordingly
            for (int j = 0; j < vertex.edgecount; j++)
            {
                System.out.print(vertex.edge[j].endvertex.label + " (" + vertex.edge[j].weight + ") ");
            }
            System.out.println();
        }
    }

    //DisplayPath()
    public void DisplayPath(int[] parentver, int endingindex)                   //Displays the path from the starting vertex to the required ending vertex accordingly
    {
        //takes the array 'parentver' which stores the parent vertex and the ending vertex index where the parent value is -1
        if (parentver[endingindex] != -1)
        {
            //Uses recursive calls accordingly to traverse from the ending vertex to the starting vertex
            DisplayPath(parentver, parentver[endingindex]);
        }
        System.out.print((char) ('A' + endingindex) + " ");
    }

    //DisplayPathWithData()
    private void DisplayPathWithData(int[] parentver, int endingindex)          //Same as DisplayPath() but additonally reads and displays any additonally associated data with each vertex on its path
    {
        //Recursively calls DisplayPathWithData() to traverse the path
        if (parentver[endingindex] != -1)
        {
            DisplayPathWithData(parentver, parentver[endingindex]);
        }

        char loc = (char) ('A' + endingindex);                                  //calculates the character label of the current vertex basing on the ending index

        //Reads data from file using FileReader() method
        String line = FileReader(loc);

        //Reads the required corressponding line and splits into separate data values and displays with the label
        String[] data = line.split(" ");
        double temp = Double.parseDouble(data[0]);
        double humidity = Double.parseDouble(data[1]);
        double windspeed = Double.parseDouble(data[2]);

        System.out.println("Location ->>> " + loc + " Temperature ->>> " + temp + " Humidity ->>> " + humidity + " Wind speed ->>> " +  windspeed);
    }


    //FileReader()
    public String FileReader(char location)                                                             //Reade the data from the required text file taking the location as a parameter
    {
        try 
        {
            //Reads the file and iterates through each line
            BufferedReader FileRdr = new BufferedReader(new FileReader("UAVdata.txt"));
            String line;
            while ((line = FileRdr.readLine()) != null)
            {
                if (line.charAt(0) == location)
                {
                    FileRdr.close();
                    return line.substring(2);
                }
            }
            FileRdr.close();     
        } 
        catch (IOException e)                                                   //If no match is found an empty string is returned 
        {
            e.printStackTrace();
        }

        return "";
    }


    /****************** Bread First and Dpeth First Searches methods ******************/

    //BreadFirstSearch()
    public void BreadFirstSearch(char startvertex, char endvertex)                  //Impelments the berdth-first search algorithm to find the shortest path between 2 vertices in the graph
    {
        boolean[] wasvisited = new boolean[vertexcount];                            //tracks visited vertices acccordingly
        int[] parentver = new int[vertexcount];                                     //tracks the parent vertices also accordingly
        
        for (int i = 0; i < vertexcount; i++)                                       //checks through each vertex iterating accordingly
        {
            wasvisited[i] = false;
            parentver[i] = -1;
        }

        int startingindex = startvertex - 'A';
        int endingindex = endvertex - 'A';

        wasvisited[startingindex] = true;
        parentver[startingindex] = -1;

        //uses a queue to process vertices in a bredth-first manner
        int[] Queue = new int[vertexcount];
        int front = 0;
        int rear = 0;
        Queue[rear++] = startingindex;

        //when the ending vertex is reached, 
        boolean PathFound = false;

        while (front < rear)
        {
            int currvertex = Queue[front++];
            if (currvertex == endingindex)
            {
                PathFound = true;
                break;
            }

            DSAGraphVertex vertex = vertices[currvertex];

            for (int i = 0; i < vertex.edgecount; i++)
            {
                int adjVertex = vertex.edge[i].endvertex.label - 'A';
                if (!wasvisited[adjVertex])
                {
                    wasvisited[adjVertex] = true;
                    parentver[adjVertex] = currvertex;
                    Queue[rear++] = adjVertex;
                }
            }
        }

        //displays the shortest path and associated data if a path exists when ending vertex is reached
        if (PathFound)
        {
            System.out.println("Shortest path from " + startvertex + " to " + endvertex + " ->>> ");
            DisplayPath(parentver, endingindex);
            System.out.println();
            DisplayPathWithData(parentver, endingindex);
        }
        else
        {
            System.out.println("No path exixts from "+ startvertex + " to " + endvertex + " !!!!");
        }
    }

    //DepthFirstSearch()
    public void DepthFirstSearch(char start, char end)                                              //Implements the depth first search algorithm to find a path between 2 vertices in the graph
    {
        boolean[] wasvisited = new boolean[vertexcount];                                            //initializes array 'wasvisited' to track the visited vertices accordingly
        int[] parentver = new int[vertexcount];                                                     //initializes array 'parentver' to track the parent vertices accordingly

        for (int i = 0; i < vertexcount; i++)
        {
            wasvisited[i] = false;
            parentver[i] = -1;
        }

        int startingindex = start - 'A';
        int endingindex = end - 'A';

        //calling the recursive helper method DepthFirstSearchUtility to perform depth first search
        DepthFirstSearchUtility(startingindex, endingindex, wasvisited, parentver);

        if (wasvisited[endingindex])
        {
            //Upon successful completion, displays the path and associated data if a path exists
            System.out.println("Path exixts from " + start + " to " + end + " ->>> ");
            DisplayPath(parentver, endingindex);
            System.out.println();
            DisplayPathWithData(parentver, endingindex);
        }
        else
        {
            System.out.println("No path exists from " + start + " to " + end + " !!!!");
        }
    }

    //DepthFirstSearchUtility()
    private void DepthFirstSearchUtility(int currvertex, int endIndex, boolean[] wasvisited, int[] parentver)           //Recursive helper method for the depth first search algorithm  
    {
        wasvisited[currvertex] = true;                      //marks the 'currvertex' which is the current vertex as visited

        if (currvertex == endIndex)                         //checks whether the current vertex is the ending vertex
        {
            return;
        }

        //assigns the currvertex index in the vertices array to the DSAGraphVertex object vertex
        DSAGraphVertex vertex = vertices[currvertex];
        for (int i = 0; i < vertex.edgecount; i++)
        {
            //recursively visits the adjacent vertices that have not been vsisted and updates the parent vertex accordingly
            int adjacentvertex = vertex.edge[i].endvertex.label - 'A';
            if (!wasvisited[adjacentvertex])
            {
                parentver[adjacentvertex] = currvertex;
                DepthFirstSearchUtility(adjacentvertex, endIndex, wasvisited, parentver);
            }
        }
    }

    
    /***************** Risk related methods *****************/

    //getRiskLevel()
    private double getRiskLevel(double temp, double humidity, double windspeed)                 //calculates the risk level based on the given temperature, humidity and wind speed parameters and assigns a risk level score which returns the highest score amomng them.
    {
        int temprisk = 0;

        if (temp > 40)
        {
            //High risk
            temprisk = 3;
        }
        else if (temp > 32)
        {
            //Medium risk
            temprisk = 2;
        }
        else
        {
            //Low risk
            temprisk = 1;
        }

        double humidityrisk = 0;

        if (humidity < 30)
        {
            //high risk
            humidityrisk = 3;
        }
        else if (humidity < 50)
        {
            //medium risk
            humidityrisk = 2;
        }
        else
        {
            //low risk
            humidityrisk = 1;
        }

        double windspeedrisk = 0;

        if (windspeed > 55)
        {
            //high risk
            windspeedrisk = 3;
        }
        else if (windspeed > 40)
        {
            //medium risk
            windspeedrisk = 2;
        }
        else 
        {
            //low risk
            windspeedrisk = 1;
        }

        //get comapred overall risk level accordingly
        double compoverallrisk = Math.max(temprisk, Math.max(humidityrisk, windspeedrisk));

        return compoverallrisk;
    }

    //Risk()
    public void Risk(char location, double temp, double humidity, double windspeed, DSAHeaps heap)          //determines the risk level for a specific vertex in the graph based on the given 
    {
        int index = location - 'A';
        DSAGraphVertex vertex = vertices[index];

        //calculates the risk level accordingly using the getRiskLevel() accordingly
        double risklvl = getRiskLevel(temp, humidity, windspeed);

        //compares it current risk level of the vertex 
        if (risklvl > vertex.risks)
        {
            //if the condition is true the risk level of the vertex is updated and then added to the 'DSAHeaps' data structure
            vertex.risks = risklvl;
            heap.add(risklvl);
        }
    }
    

    /****************** Djikstra Algorihtm related methods *********************/

    //FindMinimumDistance
    private int FindMinimumDistance(double[] distances, boolean[] wasvisited)           //Used to find the index of the vertex with the minimum distance value amomng the unvisited vertices with the inputted parameters
    {
        double minimumdistance = Double.MAX_VALUE;
        int minimumindex = -1;

        //iterates over the distance array
        for (int i = 0; i < vertexcount; i++)
        {
            //checks if the vertex is unvisited and the distance being smaller than the cuirrent minimum distance
            if (!wasvisited[i] && distances[i] < minimumdistance)
            {
                minimumdistance = distances[i];
                minimumindex = i;
            }
        }

        //returns the index of the vertex with the smallest distance
        return minimumindex;
    }

    //DisplayShortestPath
    private void DisplayShortestPath(int[] parentver, int endIndex)                     //Used to display the shortest path from the start vertex to the end vertex with the required parameters
    {
        System.out.println("Shortest Path accordingly ->>> ");

        //recursively traverses the parent vertices from the end vertex to the start vertex and prints the path in reverse order calling DisplayPath with the required parameters
        if (parentver[endIndex] != -1)
        {
            DisplayPath(parentver, parentver[endIndex]);
        }

        char loca = (char) ('A' + endIndex);
        System.out.print(loca + " ");
    }

    //DjikstraAlgorihtm()
    public void DjikstraAlgorihtm(char start, char end)                                 //implementation of Djikstra's algorithm to find the shortest path from the start vertex to the end vertex with the start and end as its parameters
    {
        int startIndex = start - 'A';
        int endIndex = end - 'A';

        //initializes the distance array with maximum values 
        double[] distances = new double[vertexcount];
        boolean[] wasvisited = new boolean[vertexcount];
        int[] parentver = new int[vertexcount];

        Arrays.fill(distances, Double.MAX_VALUE);                               //Initilizes the distance array to a maximum value (all distances calculated later will be smaller accordingly)
        Arrays.fill(wasvisited, false);                                     //sets all elemenst to false state, inidicating no vertices have been visited initially
        Arrays.fill(parentver, -1);                                             //Inidicates no parent vertices have been assigned initilally

        distances[startIndex] = 0;

        //after setting start vertex distance to zero, iterates over the vertices accordingly 
        for (int i = 0; i < (vertexcount - 1); i++)
        {
            int minimumindex = FindMinimumDistance(distances, wasvisited);                  //Selects the vertex with minimum distance amongbthe unlisited vertices
            wasvisited[minimumindex] = true;

            DSAGraphVertex currvertex = vertices[minimumindex];

            for (int j = 0; j < currvertex.edgecount; j++)
            {
                DSAGraphEdge currEdge = currvertex.edge[j];
                int adjacentindex = currEdge.endvertex.label - 'A';
                double weight = currEdge.weight;
                double NewDistance = distances[minimumindex] + weight;

                //updates distances of the adjacent vertices if a shorter path is found
                if (!wasvisited[adjacentindex] && NewDistance < distances[adjacentindex])
                {
                    distances[adjacentindex] = NewDistance;
                    parentver[adjacentindex] = minimumindex;
                }
            }
        }

        //Calls DisplayShortestPath() accordingly to display the shortest path and the distance
        DisplayShortestPath(parentver, endIndex);
        System.out.println("\nDistance ->>> " + distances[endIndex]);
    }


}
