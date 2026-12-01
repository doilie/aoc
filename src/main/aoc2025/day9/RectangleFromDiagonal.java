package aoc2025.day9;

import lib.Position;

import java.math.BigInteger;
import java.util.*;

public class RectangleFromDiagonal {
    private final String point1;
    private final String point2;
    private final int minX;
    private final int maxX;
    private final int minY;
    private final int maxY;

    RectangleFromDiagonal(String point1, String point2) {
        this.point1 = point1;
        this.point2 = point2;
        minX = Math.min(Position.getX(point1), Position.getX(point2));
        maxX = Math.max(Position.getX(point1), Position.getX(point2));
        minY = Math.min(Position.getY(point1), Position.getY(point2));
        maxY = Math.max(Position.getY(point1), Position.getY(point2));

    }

    BigInteger getArea()
    {
        int point1x = Position.getX(point1);
        int point1y = Position.getY(point1);
        int point2x = Position.getX(point2);
        int point2y = Position.getY(point2);

        BigInteger xDiff = BigInteger.valueOf(point1x - point2x).abs().add(BigInteger.ONE);
        BigInteger yDiff = BigInteger.valueOf(point1y - point2y).abs().add(BigInteger.ONE);
        return xDiff.multiply(yDiff);
    }

    boolean hasCrossingVerticalLines(Map<Integer, List<String>> verticalLines)
    {
        return hasCrossingLines(verticalLines, minX, maxX, minY, maxY);
    }

    boolean hasCrossingHorizontalLines(Map<Integer, List<String>> horizontalLines)
    {
        return hasCrossingLines(horizontalLines, minY, maxY, minX, maxX);
    }

    private boolean hasCrossingLines(Map<Integer, List<String>> lines, int minForMap, int maxForMap, int minForList, int maxForList)
    {
        if (minForMap == maxForMap || minForList == maxForList)
        {
            return true;
        }
        List<String> linesWithinMinMax = lines.entrySet().stream().filter(e -> e.getKey() > minForMap && e.getKey() < maxForMap).map(Map.Entry::getValue).flatMap(Collection::stream).toList();
        return !linesWithinMinMax.stream().filter(pos -> {
            String[] startEnd = pos.split("-");
            int min = Integer.parseInt(startEnd[0]);
            int max = Integer.parseInt(startEnd[1]);
            return (min >= minForList && max <= maxForList) ||  // within
                    (min <= minForList && max >= maxForList); // beyond
        }).toList().isEmpty();
    }
}

