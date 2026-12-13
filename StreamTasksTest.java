import java.util.*;

public class StreamTasksTest {
    private static int passed;
    private static void equal(Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) throw new AssertionError(expected + " != " + actual);
        passed++;
    }
    private static void throwsType(Class<? extends RuntimeException> type, Runnable action) {
        try { action.run(); } catch (RuntimeException e) {
            if (!type.isInstance(e)) throw new AssertionError(e);
            passed++; return;
        }
        throw new AssertionError("Expected " + type.getName());
    }
    public static void main(String[] args) {
        equal(3.0, StreamTasks.average(List.of(1, 2, 3, 4, 5)));
        equal(1.5, StreamTasks.average(List.of(1, 2)));
        throwsType(NoSuchElementException.class, () -> StreamTasks.average(List.of()));
        equal(List.of("_new_HELLO", "_new_МИР", "_new_"), StreamTasks.uppercaseWithPrefix(List.of("hello", "мир", "")));
        equal(List.of(), StreamTasks.uppercaseWithPrefix(List.of()));
        equal(List.of(1L, 9L, 16L), StreamTasks.uniqueSquares(List.of(1, 2, 2, 3, -4)));
        equal(List.of(4L, 4L), StreamTasks.uniqueSquares(List.of(-2, 2)));
        equal(List.of(), StreamTasks.uniqueSquares(List.of(1, 1)));
        equal(List.of(4611686018427387904L), StreamTasks.uniqueSquares(List.of(Integer.MIN_VALUE)));
        equal("c", StreamTasks.last(List.of("a", "b", "c")));
        equal(3, StreamTasks.last(new LinkedHashSet<>(List.of(1, 2, 3))));
        throwsType(NoSuchElementException.class, () -> StreamTasks.last(List.of()));
        equal(6L, StreamTasks.sumEven(new int[]{1, 2, 3, 4}));
        equal(0L, StreamTasks.sumEven(new int[]{1, 3}));
        equal(0L, StreamTasks.sumEven(new int[]{}));
        equal(-2L, StreamTasks.sumEven(new int[]{-4, 2}));
        equal(4294967292L, StreamTasks.sumEven(new int[]{2147483646,2147483646}));
        equal(Map.of('a', "pple", 'b', "anana", 'c', ""), StreamTasks.toMap(List.of("apple", "banana", "c")));
        equal(Map.of(), StreamTasks.toMap(List.of()));
        throwsType(IllegalArgumentException.class, () -> StreamTasks.toMap(List.of("apple", "apricot")));
        throwsType(IllegalArgumentException.class, () -> StreamTasks.toMap(List.of("")));
        System.out.println("Passed: " + passed);
    }
}
