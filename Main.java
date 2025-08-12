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
 *           -> DSAGraph.java
 *           -> DSAHeaps.java
 */

/*
 * This is the Main class for the assessment where file reading and an appropriate user interface will be displayed for the user to use the program.
 */

//Relevant imports
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;
import java.io.IOException;


public class Main 
{
    //Main method
    public static void main(String[] args) throws Exception
    {
        try 
        {
            try (Scanner scanner = new Scanner(System.in)) {
                System.out.println("\n========================================================================================================\n\n\n\t\tWelcome to monitoring the analysis program of bushfires using UAV's\n\n\n========================================================================================================\n\n");

                System.out.print("Enter file name to get the locations in the area and the distances between them: ");
                String filename1 = scanner.nextLine();

                System.out.println();
                System.out.print("Enter file name to get temperature, humidity and wind speed data of a location: ");
                String filename2 = scanner.nextLine();

                //File reading of filename1 to get vertices and edges accordingly
                BufferedReader buffRdr = new BufferedReader(new FileReader(filename1));
                String line = buffRdr.readLine();
                String[] data = line.split(" ");
                int verticescount = Integer.parseInt(data[0]);
                int edgescount = Integer.parseInt(data[1]);

                //Graph object
                DSAGraph Graph = new DSAGraph(verticescount, edgescount);

                //Heap object
                DSAHeaps RisksHeaps = new DSAHeaps(verticescount);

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

                //File reading of filename2 to get the location and temperature, humidity, wind speed acccordingly
                buffRdr = new BufferedReader(new FileReader(filename2));
                line = buffRdr.readLine();

                while (line != null)
                {
                    data = line.split(" ");
                    char location = data[0].charAt(0);
                    double temp = Double.parseDouble(data[1]);
                    double humidity = Double.parseDouble(data[2]);
                    double windspeed = Double.parseDouble(data[3]);
                    Graph.Risk(location, temp, humidity, windspeed, RisksHeaps);

                    line = buffRdr.readLine();
                }

                //Displaying the user interface 
                while (true)
                {
                    System.out.println("\n");

                    //Displaying the adjacency list for the graph
                    System.out.println("1.) Display locations along with data");
                    //Searching for the shortest path between 2 vertexes using Djikstra's algorihtm
                    System.out.println("2.) Find shortest path between 2 locations");
                    //Adding a vertex
                    System.out.println("3.) Add a location");
                    //Deleting a vertex
                    System.out.println("4.) Remove a location");
                    //Searching for a vertex
                    System.out.println("5.) Search for a specific location");
                    //Traversing through the entire graph using DFS
                    System.out.println("6.) Traverse to a location");
                    //Getting risk from DSAHeaps
                    System.out.println("7.) Get Maximum risk from a set of risks");
                    //Exiting the program
                    System.out.println("0.) Exit accordingly");

                    System.out.print("\nSelect an option from above to continue (0 to exit when analysis is finished) ->>>> ");
                    int option = scanner.nextInt();

                    System.out.println();

                    switch (option)
                    {
                        case 1:
                            //Displaying the adjacency list for the graph,
                            System.out.println("--------------------------------------------------------------------------------------------------------\n\t\t   Locations with data, displayed using an adjacency list ->>>>\n--------------------------------------------------------------------------------------------------------\n");
                            Graph.DisplayAdjacencyList();

                            break;

                        case 2:
                            //Searching for the shortest path between 2 vertexes using Djikstra's algorihtm,
                            try 
                            {
                                System.out.print("Starting location required: ");
                                char startloc = scanner.next().charAt(0);
                                System.out.print("Ending location required: ");
                                char endingloc = scanner.next().charAt(0);

                                Graph.DjikstraAlgorihtm(startloc, endingloc);

                            break;
                            } 
                            catch (Exception e) 
                            {
                                System.out.println("Invalid location !!!!");
                            }

                        case 3:
                            //Adding a vertex,
                            System.out.print("Add new location required: ");
                            char addedvertex = scanner.next().charAt(0);
                            System.out.print("location to connect: ");
                            char connectvertex = scanner.next().charAt(0);

                            System.out.print("Weight: ");
                            double weight = scanner.nextDouble();

                            Graph.addVertex(addedvertex, connectvertex, weight);

                            break;

                        case 4:
                            //Deleting a vertex,
                            System.out.print("Location to remove: ");
                            char removevertex = scanner.next().charAt(0);
                            Graph.removeVertex(removevertex);

                            break;

                        case 5:
                            //Searching for a vertex,
                            try 
                            {
                                System.out.print("Location to search for: ");
                                char searchvertex = scanner.next().charAt(0);
                                Graph.searchforvertex(searchvertex);

                            break;
                            } catch (Exception e) 
                            {
                                System.out.println("Invalid Location !!!!");
                            }

                        case 6:
                            //Traversing through the entire graph using DFS,
                            System.out.print("Starting location: ");
                            char startlocation = scanner.next().charAt(0);
                            System.out.print("Ending location: ");
                            char endinglocation = scanner.next().charAt(0);

                            System.out.println("\nPath using BFS ->>>>");
                            Graph.BreadFirstSearch(startlocation, endinglocation);

                            System.out.println("\nPath using DFS ->>>>");
                            try 
                            {
                                Graph.DepthFirstSearch(startlocation, endinglocation);
                                
                                break;
                            } catch (Exception e) 
                            {
                                System.out.println("Invalid location !!!!\n");
                            }

                        case 7:
                            //Getting risk from DSAHeaps,
                            System.out.println("Risk set accordingly ->>>>");
                            RisksHeaps.display();

                            double maximumrisk = RisksHeaps.getMax();
                            System.out.println("Maximum risk: " + maximumrisk);

                        case 0:
                            //Exiting the program,
                            System.out.println("--------------------------------------------------------------------------------------------------------\n\t\t\t\tThank you for using the program !!!! ->>>>\n--------------------------------------------------------------------------------------------------------\n");
                            System.exit(1);

                            break;

                        default:
                            //Wrong user input given as option,
                            System.out.println("Invalid option, Please try again !!!!");

                            break;
                    }
                }
            }
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
}
