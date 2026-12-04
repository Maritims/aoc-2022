package io.github.maritims.advent_of_code.common.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    public static Stream<Arguments> hasRepeatingLetterWithSingleDelimiter() {
        return Stream.of(
                Arguments.of("qjhvhtzxzqqjkmpb", true),
                Arguments.of("xxyxx", true),
                Arguments.of("uurcxstgmygtbstg", false),
                Arguments.of("ieodomkazucvgmuy", true)
        );
    }

    public static Stream<Arguments> hasRepeatedPairWithAnythingInBetween() {
        return Stream.of(
                Arguments.of("qjhvhtzxzqqjkmpb", true),
                Arguments.of("xxyxx", true),
                Arguments.of("uurcxstgmygtbstg", true),
                Arguments.of("ieodomkazucvgmuy", false)
        );
    }

    public static Stream<Arguments> unescapeString() {
        //noinspection UnnecessaryStringEscape
        return Stream.of(
                Arguments.of("""
                        ""
                        """.trim(), ""),
                Arguments.of("""
                        "abc"
                        """.trim(), "abc"),
                Arguments.of("""
                        "aaa\\\"aaa"
                        """.trim(), "aaa\"aaa"),
                Arguments.of("""
                        \\x27
                        """.trim(), "'")
        );
    }

    public static Stream<Arguments> escapeString() {
        return Stream.of(
                Arguments.of("\"\"", "\"\\\"\\\"\""),
                Arguments.of("\"abc\"", "\"\\\"abc\\\"\""),
                Arguments.of("\"aaa\\\"aaa", "\"\\\"aaa\\\\\\\"aaa\""),
                Arguments.of("\"\\x27\"", "\"\\\"\\\\x27\\\"\"")
        );
    }

    public static Stream<Arguments> lookAndSay() {
        return Stream.of(
                Arguments.of("1", "11"),
                Arguments.of("11", "21"),
                Arguments.of("21", "1211"),
                Arguments.of("1211", "111221"),
                Arguments.of("111221", "312211"),
                Arguments.of("4444333221", "44332211")
        );
    }

    public static Stream<Arguments> hasIncreasingStraightSequence() {
        return Stream.of(
                Arguments.of("hijklmmn", true),
                Arguments.of("abbceffg", false),
                Arguments.of("abc", true),
                Arguments.of("bcd", true),
                Arguments.of("cde", true),
                Arguments.of("xyz", true),
                Arguments.of("abd", false)
        );
    }

    public static Stream<Arguments> hasNoneOfTheseLetters() {
        return Stream.of(
                Arguments.of("hijklmn", false)
        );
    }

    public static Stream<Arguments> hasNonOverlappingPairs() {
        return Stream.of(
                Arguments.of("aaaa", false),
                Arguments.of("aabb", true)
        );
    }

    public static Stream<Arguments> incrementString() {
        return Stream.of(
                Arguments.of("xx", "xy"),
                Arguments.of("xy", "xz"),
                Arguments.of("xz", "ya"),
                Arguments.of("ya", "yb")
        );
    }

    public static Stream<Arguments> findDistanceTo() {
        return Stream.of(
                Arguments.of("abcdeb", 'b', 2, true, 3),
                Arguments.of("abcdeb", 'a', 2, true, 4),
                Arguments.of("roygbv", 'o', 0, true, 1),
                Arguments.of("roygbv", 'b', 1, true, 3),
                Arguments.of("roygbv", 'b', 4, true, 6),
                Arguments.of("roygbv", 'v', 0, true, 5),
                Arguments.of("roygbv", 'v', 1, true, 4),
                Arguments.of("roygbv", 'v', 2, true, 3),
                Arguments.of("roygbv", 'v', 3, true, 2),
                Arguments.of("roygbv", 'v', 4, true, 1),
                Arguments.of("roygbv", 'v', 5, true, 6)
        );
    }

    public static Stream<Arguments> provideNullOrEmptyOrBlankString() {
        return Stream.of(
                Arguments.of((String) null),
                Arguments.of(""),
                Arguments.of(" ")
        );
    }

    @ParameterizedTest
    @MethodSource
    void hasRepeatingLetterWithSingleDelimiter(String str, boolean expectedResult) {
        Assertions.assertEquals(expectedResult, StringUtils.hasRepeatingLetterWithSingleDelimiter(str));
    }

    @ParameterizedTest
    @MethodSource
    void hasRepeatedPairWithAnythingInBetween(String str, boolean expectedResult) {
        assertEquals(expectedResult, StringUtils.hasRepeatedPairWithAnythingInBetween(str));
    }

    @ParameterizedTest
    @MethodSource
    void unescapeString(String stringLiteral, String expectedResult) {
        assertEquals(expectedResult, StringUtils.unescapeString(stringLiteral));
    }

    @ParameterizedTest
    @MethodSource
    void escapeString(String str, String expectedResult) {
        assertEquals(expectedResult, StringUtils.escapeString(str));
    }

    @ParameterizedTest
    @MethodSource
    void lookAndSay(String input, String expectedResult) {
        assertEquals(expectedResult, StringUtils.lookAndSay(input));
    }

    @ParameterizedTest
    @MethodSource
    void hasIncreasingStraightSequence(String input, boolean expectedResult) {
        assertEquals(expectedResult, StringUtils.hasIncreasingStraightSequence(input));
    }

    @ParameterizedTest
    @MethodSource
    void hasNoneOfTheseLetters(String input, boolean expectedResult) {
        assertEquals(expectedResult, StringUtils.hasNoneOfTheseLetters(input, 'i', 'o', 'l'));
    }

    @ParameterizedTest
    @MethodSource
    void hasNonOverlappingPairs(String input, boolean expectedResult) {
        assertEquals(expectedResult, StringUtils.hasNonOverlappingPairs(input));
    }

    @ParameterizedTest
    @MethodSource
    void incrementString(String str, String expectedResult) {
        assertEquals(expectedResult, StringUtils.incrementString(str));
    }

    @ParameterizedTest
    @MethodSource("provideNullOrEmptyOrBlankString")
    void findDistanceTo_throws_when_haystack_is_null_or_empty_or_blank_string(String haystack) {
        assertThrows(IllegalArgumentException.class, () -> StringUtils.findDistanceTo(haystack, 'a', 0, false));
    }

    @ParameterizedTest
    @ValueSource(ints = { -1, 10, 11 })
    void findDistanceTo_throws_when_fromIndex_is_negative_or_exceeds_the_length_of_haystack(int fromIndex) {
        assertThrows(IllegalArgumentException.class, () -> StringUtils.findDistanceTo("1234567890", '1', fromIndex, false));
    }

    @Test
    void findDistanceTo_throws_when_needle_does_not_occur_within_haystack() {
        assertThrows(IllegalStateException.class, () -> StringUtils.findDistanceTo("abc", 'd', 0, false));
    }

    @Test
    void findDistanceTo_throws_when_needle_is_not_reachable() {
        assertThrows(IllegalStateException.class, () -> StringUtils.findDistanceTo("abc", 'a', 1, false));
    }

    @ParameterizedTest
    @MethodSource
    void findDistanceTo(String str, char c, int fromIndex, boolean wraparound, int expectedResult) {
        assertEquals(expectedResult, StringUtils.findDistanceTo(str, c, fromIndex, wraparound));
    }
}