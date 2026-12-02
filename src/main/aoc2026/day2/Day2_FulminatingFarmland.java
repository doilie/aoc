package aoc2026.day2;

import lib.Challenge;

public class Day2_FulminatingFarmland extends Challenge {
    public static void main(String[] args)
    {
        Day2_FulminatingFarmland day1 = new Day2_FulminatingFarmland();
        day1.doOneStarSolution();
        day1.doTwoStarSolution();
    }

    public Day2_FulminatingFarmland() {
        super("2026/day2-input.txt");
        this.parseFile();
    }

    @Override
    public void parseFile()
    {

    }

    private final Waypoint waypoint = new Waypoint("roygbv");

    @Override
    public void doOneStarSolution() {
        System.out.println("Distance traveled: " + waypoint.getDistanceTraveled(getFileContents().trim()));
    }

    @Override
    public void doTwoStarSolution() {
        System.out.println("Distance traveled for rearranged program: " + waypoint.getDistanceTraveled(waypoint.rearrangeForMaxDistance(getFileContents().trim())));
    }

}
