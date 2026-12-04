package io.github.maritims.advent_of_code.year_twelve;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class Day2Test {
    public static Stream<Arguments> solveFirstPart_withSampleInput() {
        return Stream.of(
                Arguments.of("obbvb", 16),
                Arguments.of("roygbv", 11),
                Arguments.of("vbgyor", 30),
                Arguments.of("vvvvvv", 35)
        );
    }

    @ParameterizedTest
    @MethodSource
    void solveFirstPart_withSampleInput(String input, int expected) {
        assertEquals(expected, new Day2(input).solveFirstPart());
    }

    @Test
    void solveFirstPart() {
        assertEquals(3690, new Day2().solveFirstPart());
    }

}