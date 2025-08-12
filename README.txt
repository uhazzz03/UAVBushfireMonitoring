~ Author -> Uhass Jayaweera ~
~ Curtin ID -> 21150737 ~

~ Data Strcutures & Algorithms (COMP 1002) ~
~ Final Assessment ~

~ README file which contains short descritpions of all files and dependencies, and information on how to run the program. ~



DSAGraphVertex.java -> The class represents a vertex in the graph which stores its label, while maintaining an array of all connected edges and additionally provides methods to add edges and retreive the vertex label.

DSAGraphEdge.java -> The class represents an edge present int the graph which is connecting two vertices accordingly and stores information on the end vertex it is connected to with its weight associated.

DSAGraph.java -> The class consists of having mutliple methods included where a 2D array of DSAGraphEdge objects are intitialized to represent the adjacency list of the graph. The methods will be detailed individually in the report accordingly. 

DSAHashTable.java -> The class represents a hash table data structure. This implementation allows for efficient storage and retreival of vertices using their labels. 

DSAHeaps.java -> This class represents a heap data structure where it uses an array called HeapArray to store the heap elements. This class is mainly used for the fucntion of getting the max risk in a set of risks according to the Assessment. Detailed breakdown will be given in the report.

Main.java -> This is the main class where the entire analysis program is based on. Where when the appropriate filenames are given as input the program provides the user various options on to perform functions on the code.

UnitTestDSAGraphs.java -> This is the unit test harness for the class DSAGraph. The test harness tests the methods mainly required for the function of the class DSAGraph. Provides test result in the end upon execution.

UnitTestDSAHeaps.java -> This is the unit test harness for the class DSAHeaps. The test harness tests the methods mainly required for the function of the class DSAHeaps. Provides test result in the end upon execution.


**Instructions on how to compile and run the java files.

~ Directly compiling Main.java will compile the rest of the classes accordingly using the correct commands.
~ Compile UnitTestDSAGraphs and UnitTestDSAHeaps seperately.
~ Run Main.java and enter the file which contains the vertices and edges accordingly (location.txt) and then enter the file which contains information on temperature, humidity and wind speed related to the assessment (UAVdata.txt).
~ Run both unit tests and check the ouput (Percentage of test passes should be 100% to be successful).

