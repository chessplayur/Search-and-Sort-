/*
 * Project 4.1.5
 */ 
import java.util.ArrayList;
import java.io.FileNotFoundException;

public class SearchAndSortAnalysis 
{
  public static void main(String[] args) throws FileNotFoundException
  {
    // Call the load method, replacing YourClass with your actual class name:
    
    
    // recall the algorithm to measure execution time
    Search.load();
    Sorter.load();
    double startTime = System.nanoTime();  
    /* your code here */
    double execTime = (System.nanoTime() - startTime) / 1e9;
    
  }
}