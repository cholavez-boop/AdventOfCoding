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

        ArrayDeque<Character> q = new ArrayDeque<>(Arrays.asList('r', 'o', 'y', 'g', 'b', 'v'));
        char tmp = q.peekFirst();
        //Part 1
        // int steps = 0;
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
        HashMap<Character, Integer> input = new HashMap<>();
        for (char c : data.toCharArray()) {
            if (input.containsKey(c)) {
                input.put(c, input.get(c) + 1);
            } else {
                input.put(c, 1);
            }
        }
        int steps = input.containsKey(tmp) ? 6 : 0;
        while (!input.isEmpty()) {
            steps += ((input.get(tmp)-1) * 6);
            System.out.println("Letter: " + tmp + ", Steps: " + steps);
            input.remove(tmp);
            if (input.isEmpty()) {
                break;
            }
            int iTmp = 6;
            do {
                q.addFirst(q.removeLast());
                iTmp--;
            } while (!input.containsKey(q.peekFirst()) && !input.isEmpty());
            steps += iTmp;
            tmp = q.peekFirst();
        }

        System.out.println(steps);

    }
}
