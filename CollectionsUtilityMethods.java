package Week4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsUtilityMethods {

    public static void main(String[] args) {
        // Initialize a list with unsorted integer data
        List<Integer> numbers = new ArrayList<>();
        numbers.add(42);
        numbers.add(15);
        numbers.add(89);
        numbers.add(7);
        numbers.add(53);
        numbers.add(23);

        System.out.println("Original List: " + numbers);
        System.out.println("------------------------------------------------");

        // 1. FIND MINIMUM AND MAXIMUM
        // Collections.min() and max() execute an internal linear scan to find bounds
        int minElement = Collections.min(numbers);
        int maxElement = Collections.max(numbers);

        System.out.println("Extracted Bounds Using Utilities:");
        System.out.println(" -> Minimum Element: " + minElement);
        System.out.println(" -> Maximum Element: " + maxElement);
        System.out.println("------------------------------------------------");

        // 2. SORT IN ASCENDING ORDER
        // Uses Java's modified TimSort algorithm under the hood
        Collections.sort(numbers);
        System.out.println("Sorted in Ascending Order:  " + numbers);

        // 3. SORT IN DESCENDING ORDER
        // Overloads sort with an explicit reverse-order comparator criteria
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Sorted in Descending Order: " + numbers);
    }
}