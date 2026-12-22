import java.util.*;

public class AOC_2025_09 extends AOC_Base {
    public static void main(String[] args) {
        AOC_2025_09 aoc = new AOC_2025_09();
        aoc.setInputFilePath("AOC2025_09.txt");
        ArrayList<String> inputMap = aoc.readInputFile();
        TreeMap<Integer, TreeSet<Integer>> redTiles = findTileLoc(inputMap);
        long largestArea = findArea(redTiles);
        System.out.println("Largest Area: " + largestArea);
    }

    public static TreeMap<Integer, TreeSet<Integer>> findTileLoc(ArrayList<String> inputMap) {
        TreeMap<Integer, TreeSet<Integer>> redTiles = new TreeMap<>();
        Iterator<String> itr = inputMap.iterator();
        while (itr.hasNext()) {
            String line = itr.next();
            int commaIndex = line.indexOf(',');
            Integer row = Integer.parseInt(line.substring(0, commaIndex));
            Integer col = Integer.parseInt(line.substring(commaIndex + 1));
            if (!redTiles.containsKey(row)) {
                redTiles.put(row, new TreeSet<>());
            }
            redTiles.get(row).add(col);
        }
        return redTiles;
    }

    public static void printTileLoc(TreeMap<Integer, TreeSet<Integer>> redTiles) {
        for (Map.Entry<Integer, TreeSet<Integer>> entry : redTiles.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static long findArea(TreeMap<Integer, TreeSet<Integer>> redTiles) {
        long area = 0;
        for (Map.Entry<Integer, TreeSet<Integer>> entry1 : redTiles.entrySet()) {
            for (Integer col1 : entry1.getValue()) {
                for (Map.Entry<Integer, TreeSet<Integer>> entry2 : redTiles.entrySet()) {
                    for (Integer col2 : entry2.getValue()) {
                        long height = 1 + Math.abs(entry1.getKey() - entry2.getKey());
                        long width = 1 + Math.abs(col1 - col2);
                        long thisArea = height * width;
                        //System.out.println(entry1.getKey() + "," + col1 + " to " + entry2.getKey() + "," + col2 + " = " + thisArea);
                        if (thisArea > area) {
                            area = thisArea;
                        }
                    }
                }
            }
        }
        return area;
    }
}