import java.util.*;
import java.io.*;

public class AoC_2026_02 {
    public static void main(String[] args) {
        File myObj = new File("C:/Users/lgalvez/OneDrive - Amadeus Workplace/Documents/Personal/AdventOfCode/AdventOfCoding/AoCInputs/AOC2026_02.txt");
        String data = "";
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                data = myReader.nextLine();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Something went wrong.");
            e.printStackTrace();
        }

        int steps = 0;
        ArrayDeque<Character> q = new ArrayDeque(Arrays.asList('r', 'o', 'y', 'g', 'b', 'v'));
        char tmp = q.peekFirst();
        //Part 1
        // for (char c : data.toCharArray()) {
        //     if (c == tmp) {
        //         steps += 6;
        //     } else {
        //         do {
        //             steps++;
        //             q.addLast(q.removeFirst());
        //         } while (q.peekFirst() != c);
        //         tmp = c;
        //     }
        // }

        //Part 2
        HashSet<Character> input = new HashSet<>();
        for (char c : data.toCharArray()) {
            input.add(c);
        }
        while (!input.isEmpty()) {
            while (input.contains(tmp)) {
                steps += 6;
                input.remove(tmp);
                if (!input.contains(tmp) && !input.isEmpty()) {
                    System.out.println(tmp + " is gone.");
                    int iTmp = 6;
                    do {
                        q.addFirst(q.removeLast());
                        iTmp--;
                    } while (!input.contains(q.peekFirst()));
                    steps += iTmp;
                    tmp = q.peekFirst();
                }
            }
        }

        System.out.println(steps);

    }
}
