import java.util.*;
import java.io.*;

public class Sorter {
    public static void main(String[] args) throws FileNotFoundException {
        load();
        double time = selectionSort();
        double time2 = insertionSort();
        double time3 = mergeSort();
        System.out.println(" Selection Sort Execution Time: " + time + " ns");
        System.out.println(" Insertion Sort Execution Time: " + time2 + " ns");
        System.out.println(" Merge Sort Execution Time: " + time3 + " ns");
    }

    public static void load() {
        System.out.println("Loading and sorting data...");
    }

    public static double selectionSort() throws FileNotFoundException {
        // 1. Load the file first (we don't want to time this part)
        File file = new File("books.csv");
        Scanner searchScanner = new Scanner(file);
        List<String> books = new ArrayList<>();

        while (searchScanner.hasNextLine()) {
            String line = searchScanner.nextLine();
            if (!line.trim().isEmpty()) {
                books.add(line.trim());
            }
        }
        searchScanner.close();

        // 2. Start the timer for the actual sort
        long startTime = System.nanoTime();

        // Selection Sort Logic
        for (int i = 0; i < books.size() - 1; i++) {
            int minIndex = i; // Assume the current item is the smallest

            for (int j = i + 1; j < books.size(); j++) {
                // Use compareTo to check alphabetical order
                if (books.get(j).compareToIgnoreCase(books.get(minIndex)) < 0) {
                    minIndex = j; // Found a word that comes earlier in the alphabet
                }
            }

            // Swap the found minimum element with the first element of the unsorted part
            String temp = books.get(minIndex);
            books.set(minIndex, books.get(i));
            books.set(i, temp);
        }

        long endTime = System.nanoTime();

        // 3. Print the sorted results
        System.out.println("Sorted Books:");
        for (String book : books) {
            System.out.println(" - " + book);
        }

        return (double) (endTime - startTime);
    }

    public static double insertionSort() throws FileNotFoundException {
        File file = new File("books.csv");
        Scanner searchScanner = new Scanner(file);
        List<String> books = new ArrayList<>();

        while (searchScanner.hasNextLine()) {
            String line = searchScanner.nextLine();
            if (!line.trim().isEmpty()) {
                books.add(line.trim());
            }
        }
        searchScanner.close();

        long startTime = System.nanoTime();
        for (int i = 1; i < books.size(); i++) {
            String key = books.get(i);
            int j = i - 1;

            while (j >= 0 && books.get(j).compareToIgnoreCase(key) > 0) {
                books.set(j + 1, books.get(j));
                j--;
            }
            books.set(j + 1, key);

        }
        long endTime = System.nanoTime();
        return (double) (endTime - startTime);
    }

    public static double mergeSort() throws FileNotFoundException {
        // 1. LOAD & PREPARE
        File file = new File("books.csv");
        Scanner searchScanner = new Scanner(file);
        List<String> books = new ArrayList<>();
        while (searchScanner.hasNextLine()) {
            String line = searchScanner.nextLine();
            if (!line.trim().isEmpty())
                books.add(line.trim());
        }
        searchScanner.close();

        // 2. TIME & SORT
        long startTime = System.nanoTime();

        recursiveSortAndMerge(books); // Kick off the recursion

        long endTime = System.nanoTime();
        return (double) (endTime - startTime);
    }

    private static void recursiveSortAndMerge(List<String> list) {
        // BASE CASE
        if (list.size() <= 1) {
            return;
        }
        // DIVIDE
        int mid = list.size() / 2;
        List<String> left = new ArrayList<>(list.subList(0, mid));
        List<String> right = new ArrayList<>(list.subList(mid, list.size()));

        recursiveSortAndMerge(left);
        recursiveSortAndMerge(right);

        // CONQUER (Merging right here in the same method)
        int i = 0;
        int j = 0;
        int k = 0; // Index for the merged list
        while (i < left.size() && j < right.size()) {
            if (left.get(i).compareToIgnoreCase(right.get(j)) <= 0) {
                list.set(k++, left.get(i++));
            } else {
                list.set(k++, right.get(j++));
            }
        }
        // Cleanup remaining elements
        while (i < left.size()) {

            list.set(k++, left.get(i++));
        }
        while (j < right.size()) {
            list.set(k++, right.get(j++));
        }
    }
}