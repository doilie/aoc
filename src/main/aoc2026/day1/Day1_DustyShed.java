package aoc2026.day1;

import lib.Challenge;

import java.util.List;

public class Day1_DustyShed extends Challenge {
    public static void main(String[] args)
    {
        Day1_DustyShed day1 = new Day1_DustyShed();
        day1.doOneStarSolution();
        day1.doTwoStarSolution();
    }

    private String[] idNumbers;

    public Day1_DustyShed() {
        super("2026/day1-input.txt");
        this.parseFile();
    }

    private final CommonIdList commonIdList = new CommonIdList(getFileContents().split("\\n"));

    @Override
    public void parseFile()
    {

    }

    @Override
    public void doOneStarSolution() {
        List<String> top3 = commonIdList.getIdsByCountRanking(3);
        System.out.println("Product of 3 most common ids: "
            + Integer.parseInt(top3.get(0)) * Integer.parseInt(top3.get(1)) * Integer.parseInt(top3.get(2)));
    }

    @Override
    public void doTwoStarSolution() {
        List<String> bottom3 = commonIdList.getIdsByCountRanking(-3);
        System.out.println("Product of 3 least common ids: "
                + Integer.parseInt(bottom3.get(0)) * Integer.parseInt(bottom3.get(1)) * Integer.parseInt(bottom3.get(2)));
    }

}
