package aoc2026.day2;

import java.util.HashMap;
import java.util.Map;

public class Waypoint
{
    private final Map<Character, Integer> colorPositions = new HashMap<>();
    private final int wayPointSize;

    Waypoint(String colors)
    {
        wayPointSize = colors.length();
        for (int i = 0; i < wayPointSize; i++)
        {
            colorPositions.put(colors.charAt(i), i);
        }
    }

    public int getDistanceTraveled(String program)
    {
        int distance = 0;
        int currPos = 0;

        for (int i = 0; i < program.length(); i++)
        {
            char currProgramChar = program.charAt(i);
            Integer currProgramCharColorPosition = colorPositions.get(currProgramChar);
            if (currProgramCharColorPosition != null)
            {
                if (currProgramCharColorPosition > currPos)
                {
                    distance += currProgramCharColorPosition - currPos;
                }
                else {
                    distance += wayPointSize + (currProgramCharColorPosition - currPos);
                }
                currPos = currProgramCharColorPosition;
            }
        }

        return distance;
    }
}
