/*
 * This program reads integers from input.txt, sorts them using Selection Sort,
 * and writes the sorted integers to output.txt.
 * 
 * @author KincaidBD
 * @since 2026-12-02
 * @version 1.0
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SelectSort {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        // Read integers from input.txt
        try (Scanner scanner = new Scanner(new File("/home/vscode/ICS4UC/Unit3/Unit3-03/Unit3-03-Java-SelectSort/input.txt"))) {
            while (scanner.hasNextInt()) {
                list.add(scanner.nextInt());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Either file doesnt exist or cannot be read.");
            return;
        }

        // Convert List to primitive int array to match the pseudocode
        int size = list.size();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = list.get(i);
        }

        // Sort the array using Selection Sort
        selectionSort(array, size);

        // Write the sorted array to output.txt
        try (PrintWriter writer = new PrintWriter("/home/vscode/ICS4UC/Unit3/Unit3-03/Unit3-03-Java-SelectSort/output.txt")) {
            for (int i = 0; i < size; i++) {
                writer.print(array[i] + (i < size - 1 ? " " : ""));
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not write to output.txt.");
        }
    }

    // Implementation of the Selection Sort pseudocode
    public static int[] selectionSort(int[] array, int size) {
        // repeat (size - 1) times
        for (int i = 0; i < size - 1; i++) {
            // set the first unsorted element as the minimum
            int minIndex = i;

            // for each of the unsorted elements
            for (int j = i + 1; j < size; j++) {
                // if element < currentMinimum
                if (array[j] < array[minIndex]) {
                    // set element as new minimum
                    minIndex = j;
                }
            }

            // swap minimum with first unsorted position
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
        return array;
    }
}