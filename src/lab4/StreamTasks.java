package lab4;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class StreamTasks {
    private StreamTasks() {
    }

    public static OptionalDouble average(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .average();
    }

    public static List<String> uppercaseWithPrefix(List<String> strings) {
        return strings.stream()
                .map(value -> "_new_" + value.toUpperCase(Locale.ROOT))
                .toList();
    }

    public static List<Long> uniqueSquares(List<Integer> numbers) {
        Map<Integer, Long> counts = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return numbers.stream()
                .filter(number -> counts.get(number) == 1L)
                .map(number -> (long) number * number)
                .toList();
    }

    public static <T> T lastElement(Collection<T> elements) {
        return elements.stream()
                .map(Optional::ofNullable)
                .reduce((previous, current) -> current)
                .orElseThrow(() -> new NoSuchElementException("Коллекция пуста"))
                .orElse(null);
    }

    public static long sumEvenNumbers(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(number -> number % 2 == 0)
                .asLongStream()
                .sum();
    }

    public static Map<String, String> mapByFirstCharacter(List<String> strings) {
        return strings.stream()
                .map(value -> {
                    if (value.isEmpty()) {
                        throw new IllegalArgumentException("У пустой строки нет первого символа");
                    }
                    int firstCharacterEnd = value.offsetByCodePoints(0, 1);
                    return Map.entry(value.substring(0, firstCharacterEnd), value.substring(firstCharacterEnd));
                })
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
