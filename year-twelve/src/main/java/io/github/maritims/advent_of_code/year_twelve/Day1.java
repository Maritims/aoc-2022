package io.github.maritims.advent_of_code.year_twelve;

import io.github.maritims.advent_of_code.common.PuzzleSolver;
import io.github.maritims.advent_of_code.common.tuples.Tuple2;

import java.util.*;
import java.util.stream.Collectors;

public class Day1 extends PuzzleSolver<Long, Long> {
    private Tuple2<Long, Long> solution;

    /**
     * This solves both parts of the puzzle, but sorts the {@code counts} map twice.
     * This could be optimised to solve the puzzle in a single pass of map entries by tracking the 3 smallest and largest counts.
     * However, I cannot be bothered with that at this point since the puzzle input doesn't require it.
     */
    Tuple2<Long, Long> solveBothParts() {
        if (solution == null) {
            var lines = loadInput();

            var counts = lines.stream()
                    .collect(Collectors.toMap(
                            line -> line,
                            line -> 1,
                            Integer::sum,
                            HashMap::new
                    ));

            var part1 = counts.entrySet()
                    .stream()
                    .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                    .limit(3)
                    .mapToLong(entry -> Long.parseLong(entry.getKey()))
                    .reduce(1L, Math::multiplyExact);

            var part2 = counts.entrySet()
                    .stream()
                    .sorted(Map.Entry.comparingByValue())
                    .limit(3)
                    .mapToLong(entry -> Long.parseLong(entry.getKey()))
                    .reduce(1L, Math::multiplyExact);

            solution = new Tuple2<>(part1, part2);
        }
        return solution;
    }

    @Override
    public Long solveFirstPart() {
        return solveBothParts().item1();
    }

    @Override
    public Long solveSecondPart() {
        return solveBothParts().item2();
    }
}