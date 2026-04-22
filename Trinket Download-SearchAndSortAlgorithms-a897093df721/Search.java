import java.util.*;
import java.io.*;

public class Search {
    private static String sentimentValue = "0.0";

    public static void main(String[] args) throws FileNotFoundException {
        load();

        // Example calls
        double time1 = linearSearch("happiness");
        double time2 = iterativeBinarySearch("happiness");
        double time3 = recursiveBinarySearch("happiness");

        System.out.println("Linear Search Time: " + time1 + " ns");
        System.out.println("Iterative Binary Search Time: " + time2 + " ns");
        System.out.println("Recursive Binary Search Time: " + time3 + " ns");
    }

    public static void load() {
        System.out.println("Searching data...");
    }

    public static double linearSearch(String phrase) throws FileNotFoundException {
        long startTime = System.nanoTime();
        File file = new File("sentiments.csv");
        Scanner searchScanner = new Scanner(file);

        while (searchScanner.hasNextLine()) {
            String line = searchScanner.nextLine();
            String[] parts = line.split(",");

            // Added .trim() to ignore accidental spaces in CSV
            if (parts[0].trim().equalsIgnoreCase(phrase)) {
                sentimentValue = parts[1].trim();
                System.out.println("Sentiment: " + sentimentValue + ", for word: " + phrase);
                break;
            }
        }
        searchScanner.close();
        long endTime = System.nanoTime();
        return (double) (endTime - startTime);
    }

    public static double iterativeBinarySearch(String phrase) throws FileNotFoundException {
        long startTime = System.nanoTime();

        File file = new File("sentiments.csv");
        Scanner searchScanner = new Scanner(file);
        List<String> dataList = new ArrayList<>();
        while (searchScanner.hasNextLine()) {
            dataList.add(searchScanner.nextLine());
        }
        searchScanner.close();
        Collections.sort(dataList);

        int left = 0;
        int right = dataList.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            String[] parts = dataList.get(mid).split(",");
            String currentWord = parts[0].trim(); // Added .trim()

            int compare = currentWord.compareToIgnoreCase(phrase);
            if (compare == 0) {
                sentimentValue = parts[1].trim(); // Added .trim()
                break;
            } else if (compare < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        long endTime = System.nanoTime();
        return (double) (endTime - startTime);
    }

    public static double recursiveBinarySearch(String phrase) throws FileNotFoundException {
        long startTime = System.nanoTime();

        File file = new File("sentiments.csv");
        Scanner searchScanner = new Scanner(file);
        List<String> dataList = new ArrayList<>();
        while (searchScanner.hasNextLine()) {
            dataList.add(searchScanner.nextLine());
        }
        searchScanner.close();
        Collections.sort(dataList);

        // FIX: Assigned the result to sentimentValue so main can see it
        sentimentValue = recursiveBinarySearch(dataList, phrase, 0, dataList.size() - 1);

        if (!sentimentValue.equals("0.0")) {
        }

        long endTime = System.nanoTime();
        return (double) (endTime - startTime);
    }

    private static String recursiveBinarySearch(List<String> dataList, String phrase, int left, int right) {
        if (left > right)
            return "0.0";

        int mid = left + (right - left) / 2;
        String[] parts = dataList.get(mid).split(",");

        int compare = parts[0].trim().compareToIgnoreCase(phrase); // Added .trim()

        if (compare == 0)
            return parts[1].trim(); // Added .trim()

        if (compare < 0) {
            return recursiveBinarySearch(dataList, phrase, mid + 1, right);
        } else {
            return recursiveBinarySearch(dataList, phrase, left, mid - 1);
        }
    }
}