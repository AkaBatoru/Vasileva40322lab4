import java.util.*;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Практическая работа № 4. Stream API");
            while (true) {
                System.out.println("\n1. Среднее значение\n2. Верхний регистр и префикс\n3. Квадраты уникальных элементов\n4. Последний элемент\n5. Сумма чётных чисел\n6. Преобразование в Map\n0. Выход");
                System.out.print("Ваш выбор: ");
                if (!scanner.hasNextLine()) return;
                String choice = scanner.nextLine().trim();
                if (choice.equals("0")) return;
                if (!Set.of("1", "2", "3", "4", "5", "6").contains(choice)) {
                    System.out.println("Неизвестный пункт меню.");
                    continue;
                }
                System.out.print(Set.of("1", "3", "5").contains(choice)
                        ? "Введите целые числа через пробел: "
                        : "Введите строки через точку с запятой (;): ");
                if (!scanner.hasNextLine()) return;
                String input = scanner.nextLine();
                try {
                    Object result = switch (choice) {
                        case "1" -> StreamTasks.average(parseNumbers(input));
                        case "2" -> StreamTasks.uppercaseWithPrefix(parseStrings(input));
                        case "3" -> StreamTasks.uniqueSquares(parseNumbers(input));
                        case "4" -> StreamTasks.last(parseStrings(input));
                        case "5" -> StreamTasks.sumEven(parseNumbers(input).stream().mapToInt(Integer::intValue).toArray());
                        case "6" -> StreamTasks.toMap(parseStrings(input));
                        default -> throw new IllegalStateException();
                    };
                    System.out.println("Результат: " + result);
                } catch (IllegalArgumentException | NoSuchElementException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }
    }

    public static List<Integer> parseNumbers(String input) {
        return input.isBlank() ? List.of() : Arrays.stream(input.trim().split("\\s+"))
                .map(Integer::valueOf).toList();
    }

    public static List<String> parseStrings(String input) {
        return input.isEmpty() ? List.of() : Arrays.stream(input.split(";", -1))
                .map(String::strip).toList();
    }
}
