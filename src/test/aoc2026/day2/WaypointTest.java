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

    @ParameterizedTest
    @MethodSource("provideProgramsForRoygbv")
    void testGetDistanceTraveled(String program, int distance)
    {
        Waypoint waypoint = new Waypoint("roygbv");
        assertEquals(distance, waypoint.getDistanceTraveled(program));
    }
}