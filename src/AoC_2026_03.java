import java.util.*;
import java.io.*;

public class AoC_2026_03 extends AOC_Base{
    public static void main(String[] args) {
        AoC_2026_03 file = new AoC_2026_03();
        file.setInputFilePath("AOC2026_03.txt");
        //file.setInputFilePath("AOC_TEST.txt");
        ArrayList<String> input = file.readInputFile();
        System.out.println("Squares: " + findSquares(input));
    }

    public static int findSquares(ArrayList<String> map) {
        int row = map.size();
        int col = map.get(0).length();
        char[][] arrMap = new char[row][col];
        for (int i = 0; i < map.size(); i++) {
            arrMap[i] = map.get(i).toCharArray();
        }

        int sqrCount = 0;
        for (int i = 0; i < row - 1; i++) {
            for (int j = 0; j < col - 1; j++) {
                if (arrMap[i][j] == '#' && map.get(i).substring(j+1).contains("#")) {
                    ArrayList<Integer> rCorners = upperRightCorner(map.get(i).substring(j+1));
                    for (int rCorner : rCorners) {
                        int shiftLeft = i + rCorner + 1;
                        if (shiftLeft >= row) continue;
                        int shiftRight = j + rCorner + 1;
                        if (isSquare(arrMap[shiftLeft][j], arrMap[shiftLeft][shiftRight])) {
                            // System.out.println(i + ", " + j);
                            // System.out.println(arrMap[i][j] + " " + arrMap[shiftLeft][j] + " " + arrMap[i][shiftRight] + " " + arrMap[shiftLeft][shiftRight]);
                            sqrCount++;
                        }
                    }
                }
            }
        }

        return sqrCount;
    }

    public static ArrayList<Integer> upperRightCorner(String line) {
        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == '#') {
                indices.add(i);
            }
        }
        return indices;
    }

    public static boolean isSquare(char a, char b) {
        if (a != '#') {return false;}
        if (b != '#') {return false;}
        return true;
    }

    public static void printMap(ArrayList<String> map) {
        for (String line : map) {
            System.out.println(line);
        }
    }
}
