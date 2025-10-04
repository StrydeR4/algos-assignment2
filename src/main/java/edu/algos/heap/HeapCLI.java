import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class HeapCLI {

    public static void main(String[] args) {
        MinHeap<Integer> heap = new MinHeap<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("MinHeap CLI (Integer). Введите 'help' для списка команд.");

        while (true) {
            try {
                System.out.print("> ");
                String line = reader.readLine();
                if (line == null) break;
                line = line.trim();
                if (line.isEmpty()) continue;
                StringTokenizer st = new StringTokenizer(line);
                String cmd = st.nextToken().toLowerCase();

                switch (cmd) {
                    case "insert": {
                        if (!st.hasMoreTokens()) {
                            System.out.println("Usage: insert <int>");
                            break;
                        }
                        int v = Integer.parseInt(st.nextToken());
                        heap.insert(v);
                        System.out.println("Inserted: " + v);
                        break;
                    }
                    case "extract": {
                        try {
                            Integer min = heap.extractMin();
                            System.out.println("Extracted min: " + min);
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                    }
                    case "peek":
                    case "get": {
                        try {
                            System.out.println("Min: " + heap.getMin());
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                    }
                    case "decrease": {
                        if (!st.hasMoreTokens()) {
                            System.out.println("Usage: decrease <index> <newValue>");
                            break;
                        }
                        int idx = Integer.parseInt(st.nextToken());
                        if (!st.hasMoreTokens()) {
                            System.out.println("Usage: decrease <index> <newValue>");
                            break;
                        }
                        int newVal = Integer.parseInt(st.nextToken());
                        try {
                            heap.decreaseKey(idx, newVal);
                            System.out.println("decreaseKey at idx " + idx + " -> " + newVal);
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                    }
                    case "merge": {
                        if (!st.hasMoreTokens()) {
                            System.out.println("Usage: merge <filepath>");
                            break;
                        }
                        String path = st.nextToken();
                        File f = new File(path);
                        if (!f.exists()) {
                            System.out.println("File not found: " + path);
                            break;
                        }
                        try {
                            Integer[] arr = readIntsFromFile(f);
                            MinHeap<Integer> other = new MinHeap<>(arr);
                            heap = MinHeap.merge(heap, other);
                            System.out.println("Merged with heap loaded from " + path);
                        } catch (Exception e) {
                            System.out.println("Error reading file: " + e.getMessage());
                        }
                        break;
                    }
                    case "print": {
                        System.out.println(heap);
                        break;
                    }
                    case "metrics": {
                        System.out.println(heap.getMetrics());
                        break;
                    }
                    case "generate": {
                        if (!st.hasMoreTokens()) {
                            System.out.println("Usage: generate <n>");
                            break;
                        }
                        int n = Integer.parseInt(st.nextToken());
                        java.util.Random rnd = new java.util.Random();
                        for (int i = 0; i < n; i++) heap.insert(rnd.nextInt(1000000));
                        System.out.println("Generated and inserted " + n + " random ints.");
                        break;
                    }
                    case "help": {
                        System.out.println("Commands: insert <int>, extract, peek, decrease <index> <newValue>, merge <file>, print, metrics, generate <n>, exit");
                        break;
                    }
                    case "exit": {
                        System.out.println("Bye.");
                        return;
                    }
                    default:
                        System.out.println("Unknown command. Type 'help'.");
                }

            } catch (Exception e) {
                System.out.println("Exception while processing input: " + e.getMessage());
            }
        }
    }

    private static Integer[] readIntsFromFile(File f) throws Exception {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] toks = line.trim().split("\\s+");
                for (String t : toks) {
                    if (t.isEmpty()) continue;
                    list.add(Integer.parseInt(t));
                }
            }
        }
        return list.toArray(new Integer[0]);
    }
}
