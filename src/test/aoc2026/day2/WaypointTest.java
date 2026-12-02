package aoc2026.day2;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class WaypointTest
{
    private static Stream<Arguments> provideProgramsForRoygbv()
    {
        return Stream.of(
                Arguments.of("obbvb", 16),
                Arguments.of("roygbv", 11),
                Arguments.of("vbgyor", 30),
                Arguments.of("vvvvvv", 35)
        );
    }

    private static Stream<Arguments> provideProgramsToRearrange()
    {
        return Stream.of(
                Arguments.of("rybryb", "rrbbyy", 32),
                Arguments.of("vrvbvg", "rvvvbg", 33),
                Arguments.of("groovyyoyo", "rvgyyyoooo", 55),
                Arguments.of("roygbvroygbvroygbv", "rrrvvvbbbgggyyyooo", 103)
        );
    }

    @ParameterizedTest
    @MethodSource("provideProgramsForRoygbv")
    void testGetDistanceTraveled(String program, int distance)
    {
        Waypoint waypoint = new Waypoint("roygbv");
        assertEquals(distance, waypoint.getDistanceTraveled(program));
    }

    @ParameterizedTest
    @MethodSource("provideProgramsToRearrange")
    void testGetDistanceTraveledRearranged(String program, String rearranged, int distance)
    {
        Waypoint waypoint = new Waypoint("roygbv");
        String rearrangedResult = waypoint.rearrangeForMaxDistance(program);
        assertEquals(rearranged, rearrangedResult);
        assertEquals(distance, waypoint.getDistanceTraveled(rearrangedResult));
    }
}