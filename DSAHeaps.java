/*
 * Author -> Uhass Jayaweera
 * Curtin ID -> 21150737
 */

/*
 * Data Structures & Algorithms (COMP 1002)
 * Final Assessment
 */

/*
 * Implementation of the Heaps class and the methods used accordingly along with additional methods required for the assessment.
 */

public class DSAHeaps 
{
    //instance variables
    private int MaxSize;
    private int currSize;
    //an array to store the elements
    private double[] HeapArray;

    //constructor
    public DSAHeaps(int MaxSize)
    {
        this.MaxSize = MaxSize;
        HeapArray = new double[MaxSize];
        currSize = 0;
    }

    /************* Accessors ************/

    //isEmpty()
    public boolean isEmpty()                                    
    {
        return currSize == 0;
    }

    //isFull()
    public boolean isFull()
    {
        return currSize == MaxSize;
    }

    //getMax()
    public double getMax()
    {
        if (isEmpty())
        {
            System.out.println("Heap is empty !!!!\nCannot get maximum value therefore !!!!");

            return -1;
        }

        //retrieves maximum value from the root of the heap(HeapArray[0]) and replaces it with the last element in the heap
        double maximumvalue = HeapArray[0];
        HeapArray[0] = HeapArray[currSize - 1];
        currSize--;
        //calls heapifyDown() to restore the heap property by mocing new root element down to its appropriate postion
        heapifyDown(0);

        return maximumvalue;
    }


    /************* Mutators ************/

    //add()
    public void add(double value)                                           //checks whether heap is full and adds element accordingly if not
    {
        if (isFull())
        {
            System.out.println("Heap is full !!!!\nCannot add new value to Heap !!!!");
        }

        HeapArray[currSize] = value;
        heapifyUp(currSize);
        //increment accordingly
        currSize++;
    }

    //heapifyUp()
    public void heapifyUp(int index)                                        //Restores heap property by moving the element at the given indes to its appropriate position
    {
        int parent = ((index - 1) / 2);
        double bottomindex = HeapArray[index];

        //compares the element with its parent and swaps them if the parent is smaller, continues until the element reaches its correct postion in the heap
        while (index > 0 && HeapArray[parent] < bottomindex)
        {
            HeapArray[index] = HeapArray[parent];
            index = parent;
            parent = ((parent - 1) / 2);
        }

        HeapArray[index] = bottomindex;
    }

    //heapifyDown(
    public void heapifyDown(int index)                                      //Restores heap property by moving the element at the given index down to its appropriate position
    {
        double topindex = HeapArray[index];

        while (index < currSize / 2)
        {
            int leftChild = (2*index + 1);
            int rightChild = leftChild + 1;
            int Biggerchild;

            //compares the element with its children and swaps it with the larger child accordingly if necessary, continues until the heap reaches the correct position in the heap
            if (rightChild < currSize && HeapArray[leftChild] < HeapArray[rightChild])
            {
                Biggerchild = rightChild;
            }
            else
            {
                Biggerchild = leftChild;
            }

            if (topindex >= HeapArray[Biggerchild])
            {
                break;
            }

            HeapArray[index] = HeapArray[Biggerchild];
            index = Biggerchild;
        }

        HeapArray[index] = topindex;
    }

    //display()
    public void display()                                               //displays the lements in the heap when called accordingly
    {
        System.out.print("Heap ->>>");

        //iterates over the 'HeapArray' and prints each element separated by a comma
        for (int i = 0; i < currSize; i++)
        {
            System.out.print(HeapArray[i] + ", ");
        }

        System.out.println();
    }

}
