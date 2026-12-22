import java.util.*;
import java.io.*;

public class AoC_2026_01 {
    public static void main(String[] args) {
        HashMap<String, Integer> inputMap = new HashMap<>();

        File myObj = new File("C:/Users/lgalvez/OneDrive - Amadeus Workplace/Documents/Personal/AdventOfCode/AdventOfCoding/AoCInputs/AOC2026_01.txt");
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                if (inputMap.containsKey(data)) {
                    inputMap.put(data, inputMap.get(data) + 1);
                } else {
                    inputMap.put(data, 1);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Something went wrong.");
            e.printStackTrace();
        }

        Long prod = 1L;
        for (int i = 0; i < 3; i++) {
            String sTemp = "";
            int iTemp = Integer.MAX_VALUE;
            for (Map.Entry<String, Integer> entry : inputMap.entrySet()) {
                //Part 1 (iTemp start w/ 0)
                // if (entry.getValue() > iTemp) {
                //     iTemp = entry.getValue();
                //     sTemp = entry.getKey();
                // }
                //part 2 (iTemp starts w/ Integer.MAX_VALUE)
                if (entry.getValue() < iTemp) {
                    iTemp = entry.getValue();
                    sTemp = entry.getKey();
                }
            }
            prod *= Long.parseLong(sTemp);
            inputMap.remove(sTemp);
            iTemp = Integer.MAX_VALUE;
            sTemp = "";
        }

        System.out.println(prod);
    }
}
