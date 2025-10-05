package edu.algos.heap;

import edu.algos.heap.MinHeapImpl;
import edu.algos.heap.MinHeap;
import java.util.Scanner;

public class HeapCLI {
    public static void main(String[] args) {
        MinHeapImpl<Integer> heap = new MinHeapImpl<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Type 'help' for available commands.");

        while (true) {
            System.out.print("> ");
            String[] parts = scanner.nextLine().trim().split(" ");
            String command = parts[0].toLowerCase();

            switch (command) {
                case "insert":
                    if (parts.length < 2) {
                        System.out.println("Usage: insert <number>");
                        break;
                    }
                    int value = Integer.parseInt(parts[1]);
                    heap.insert(value);
                    System.out.println("Inserted: " + value);
                    break;

                case "extract":
                    Integer min = heap.extractMin();
                    if (min != null)
                        System.out.println("Extracted min: " + min);
                    else
                        System.out.println("Heap is empty.");
                    break;

                case "peek":
                    Integer peek = heap.peek();
                    if (peek != null)
                        System.out.println("Min: " + peek);
                    else
                        System.out.println("Heap is empty.");
                    break;

                case "size":
                    System.out.println("Current size: " + heap.size());
                    break;

                case "metrics":
                    System.out.println(heap.getMetrics().summary());
                    break;

                case "exit":
                    System.out.println("Bye.");
                    return;

                case "help":
                    System.out.println("Commands:");
                    System.out.println(" insert <num>  - add element");
                    System.out.println(" extract       - remove min element");
                    System.out.println(" peek          - show min element");
                    System.out.println(" size          - show heap size");
                    System.out.println(" metrics       - show heap performance stats");
                    System.out.println(" exit          - quit program");
                    break;

                default:
                    System.out.println("Unknown command. Type 'help'.");
                    break;
            }
        }
    }
}
