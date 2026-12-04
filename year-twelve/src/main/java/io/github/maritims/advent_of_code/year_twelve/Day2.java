package io.github.maritims.advent_of_code.year_twelve;

import io.github.maritims.advent_of_code.common.PuzzleSolver;
import io.github.maritims.advent_of_code.common.util.StringUtils;

public class Day2 extends PuzzleSolver<Integer, Integer> {
    private static final String PATTERN = "roygbv";

    public Day2() {
    }

    public Day2(String input) {
        super(input);
    }

    @Override
    public Integer solveFirstPart() {
        var waypoints       = loadInput().getFirst();
        var totalDistance   = 0;
        var currentPosition = 0;

        for (var i = 0; i < waypoints.length(); i++) {
            var needle       = waypoints.charAt(i);
            var nextPosition = PATTERN.indexOf(needle);
            var distance     = StringUtils.findDistanceTo(PATTERN, needle, currentPosition, true);

            currentPosition = nextPosition;
            totalDistance += distance;
        }

        return totalDistance;
    }

    @Override
    public Integer solveSecondPart() {
        return 0;
    }
}
