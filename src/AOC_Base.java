import java.util.*;
import java.io.*;

public class AOC_Base {
    //String inputFilePath = "D:/Real Life/Oracle/NonWork/AoC_2025/AdventOfCoding/AoCInputs/";
    String inputFilePath = "C:/Users/lgalvez/OneDrive - Amadeus Workplace/Documents/Personal/AdventOfCode/AdventOfCoding/AoCInputs/AOC2026_02.txt";

    public void setInputFilePath(String inputFilePath) {
        this.inputFilePath += inputFilePath;
    }

    public String getInputFilePath() {
        return inputFilePath;
    }

    public ArrayList<String> readInputFile() {
        File myObj = new File(inputFilePath);
        ArrayList<String> input = new ArrayList<>();
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String nextLine = myReader.nextLine();
                input.add(nextLine);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File was not found at " + inputFilePath);
            e.printStackTrace();
        }
        return input;
    }
}
