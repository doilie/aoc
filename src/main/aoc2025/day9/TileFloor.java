package aoc2025.day9;

import lib.Position;

import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;

public class TileFloor {
    private final Set<RectangleFromDiagonal> rectangles = new HashSet<>();
    private final Map<Integer, List<String>> verticalGreenTiles = new HashMap<>();
    private final Map<Integer, List<String>> horizontalGreenTiles = new HashMap<>();

    TileFloor(String input) {
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        String[] lines = input.split("\\n");
        Set<String> redTiles = new HashSet<>();
        for (int i = 0; i < lines.length - 1; i++) {
            String point1 = lines[i];
            int point1X = Position.getX(point1);
            int point1Y = Position.getY(point1);
            if (point1X < minX)
            {
                minX = point1X;
            }
            if (point1X > maxX)
            {
                maxX = point1X;
            }
            if (point1Y < minY)
            {
                minY = point1Y;
            }
            if (point1Y > maxY)
            {
                maxY = point1Y;
            }
            redTiles.add(point1);
            for (int j = i + 1; j < lines.length; j++) {
                String point2 = lines[j];
                int point2X = Position.getX(point1);
                int point2Y = Position.getY(point1);
                if (point2X < minX)
                {
                    minX = point1X;
                }
                if (point2X > maxX)
                {
                    maxX = point1X;
                }
                if (point2Y < minY)
                {
                    minY = point1Y;
                }
                if (point2Y > maxY)
                {
                    maxY = point1Y;
                }
                redTiles.add(point2);
                RectangleFromDiagonal rectangleFromDiagonal = new RectangleFromDiagonal(point1, point2);
                rectangles.add(rectangleFromDiagonal);
            }
        }

        for (int x = minX; x <= maxX; x++)
        {
            int tmpX = x;
            List<String> redTilesInColumn = redTiles.stream().filter(s -> s.startsWith(tmpX + ",")).sorted(Comparator.comparingInt(Position::getY)).toList();
            List<String> verticalGreenTilesInColumn = new ArrayList<>();
            for (int i = 0; i < redTilesInColumn.size(); i += 2)
            {
                int firstPointY = Position.getY(redTilesInColumn.get(i));
                int secondPointY = Position.getY(redTilesInColumn.get(i + 1));
                verticalGreenTilesInColumn.add(firstPointY  + "-" + secondPointY);
            }
            if (!verticalGreenTilesInColumn.isEmpty()) {
                verticalGreenTiles.put(tmpX, verticalGreenTilesInColumn);
            }
        }

        for (int y = minY; y <= maxY; y++)
        {
            int tmpY = y;
            List<String> redTilesInRow = redTiles.stream().filter(s -> s.endsWith("," + tmpY)).sorted(Comparator.comparingInt(Position::getX)).toList();
            List<String> horizontalGreenTilesInRow = new ArrayList<>();
            for (int i = 0; i < redTilesInRow.size(); i += 2)
            {
                int firstPointX = Position.getX(redTilesInRow.get(i));
                int secondPointX = Position.getX(redTilesInRow.get(i + 1));
                horizontalGreenTilesInRow.add(firstPointX  + "-" + secondPointX);
            }
            if (!horizontalGreenTilesInRow.isEmpty()) {
                horizontalGreenTiles.put(tmpY, horizontalGreenTilesInRow);
            }
        }


    }

    BigInteger getLargestRedRectangleArea()
    {
        return getLargestRedRectangleArea(rectangles);
    }

    BigInteger getLargestRedRectangleWithinGreenLines()
    {
        Set<RectangleFromDiagonal> rectanglesWithoutCrossingLines = rectangles.stream().filter(r -> !r.hasCrossingVerticalLines(verticalGreenTiles) && !r.hasCrossingHorizontalLines(horizontalGreenTiles)).collect(Collectors.toSet());
        System.out.println(rectanglesWithoutCrossingLines.size());
        return getLargestRedRectangleArea(rectanglesWithoutCrossingLines);
    }

    private static BigInteger getLargestRedRectangleArea(Set<RectangleFromDiagonal> rectangles)
    {
        BigInteger largestRedRectangleArea = BigInteger.ZERO;
        for (RectangleFromDiagonal rectangle : rectangles)
        {
            BigInteger area = rectangle.getArea();
            if (area.compareTo(largestRedRectangleArea) > 0)
            {
                largestRedRectangleArea = area;
                System.out.println(largestRedRectangleArea);
            }
        }
        return largestRedRectangleArea;
    }
}
