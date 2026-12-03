package io.github.maritims.advent_of_code.year_twelve;

import io.github.maritims.advent_of_code.common.testing.DayTest;
import org.junit.jupiter.api.Test;
import org.mockito.Spy;

import static org.junit.jupiter.api.Assertions.*;

class Day1Test extends DayTest<Day1> {
    @Spy
    Day1 sut;

    @Test
    void solveFirstPart_withSampleInput() {
        mockLoadInput(sut, """
                57
                57
                55
                57
                76
                78
                57
                45
                43
                78
                43
                76
                43
                78
                57
                45
                57
                76
                43
                43
                76
                """);
        assertEquals(186276L, sut.solveFirstPart());
    }

    @Test
    void solveFirstPart() {
        assertEquals(82169685, sut.solveFirstPart());
    }

    @Test
    void solveSecondPart() {
        assertEquals(201179790, sut.solveSecondPart());
    }
}