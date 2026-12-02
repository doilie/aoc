package aoc2026.day2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Waypoint
{
    private final List<Character> colors = new ArrayList<>();

    Waypoint(String colors)
    {
        for (int i = 0; i < colors.length(); i++)
        {
            this.colors.add(colors.charAt(i));
        }
    }

    public int getDistanceTraveled(String program)
    {
        int distance = 0;
        int currPos = 0;

        for (int i = 0; i < program.length(); i++)
        {
            char currProgramChar = program.charAt(i);
            int currProgramCharColorPosition = colors.indexOf(currProgramChar);
            if (currProgramCharColorPosition > currPos)
            {
                distance += currProgramCharColorPosition - currPos;
            }
            else {
                distance += colors.size() + (currProgramCharColorPosition - currPos);
            }
            currPos = currProgramCharColorPosition;
        }

        return distance;
    }

    public String rearrangeForMaxDistance(String program)
    {
        Map<Character, Integer> charCount = new HashMap<>();
        for (int i = 0; i < program.length(); i++)
        {
            char currProgramChar = program.charAt(i);
            charCount.putIfAbsent(currProgramChar, 0);
            charCount.put(currProgramChar, charCount.get(currProgramChar) + 1);
        }

        StringBuilder sb = new StringBuilder();
        sb.repeat(String.valueOf(colors.getFirst()), charCount.get(colors.getFirst()));
        for (int i = colors.size() - 1; i > 0; i--)
        {
            if (charCount.get(colors.get(i)) != null)
            {
                sb.repeat(String.valueOf(colors.get(i)), charCount.get(colors.get(i)));
            }
        }

        return sb.toString();
    }
}
