import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Данные для проверки
        List<Integer> numbers = Arrays.asList(10, 3, 7, 2, 8, 8, 15, 1);
        List<String> strings = Arrays.asList("apple", "banana", "Avocado", "cherry", "apricot");

        System.out.println("--- Задания 1-7 (Стримы) ---");

        // 1.Фильтр четных чисел
        List<Integer> evenNums = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("1. Четные: " + evenNums);

        // 2.Строки в верхний регистр
        List<String> upperStrings = strings.stream()
                .map(s -> s.toUpperCase())
                .collect(Collectors.toList());
        System.out.println("2. Капс: " + upperStrings);

        // 3.Сколько строк начинается с маленькой или большоц А
        long countA = strings.stream()
                .filter(s -> s.toLowerCase().startsWith("a")) // тут я в нижний регисстр все делаю
                .count();
        System.out.println("3. Начинаются на А: " + countA);

        // 4.Сортировка по убыванию
        List<Integer> sortedDesc = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("4. По убыванию: " + sortedDesc);

        // 5.Мин макс
        int max = numbers.stream().max(Integer::compareTo).get();
        int min = numbers.stream().min((a, b) -> a.compareTo(b)).get();
        System.out.println("5. Max: " + max + ", Min: " + min);

        // 6.Дубликаты
        List<Integer> noDups = numbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("6. Без дубликатов: " + noDups);

        // 7. Слепить строки
        String joined = strings.stream()
                .collect(Collectors.joining(", "));
        System.out.println("7. Склеенная строка: " + joined);


        System.out.println("\n--- Задания 8-11 (Стримы с объектами) ---");

        List<Student> studs = Arrays.asList(
                new Student("Ivan", "A1", 3.2),
                new Student("Anna", "B2", 3.8),
                new Student("Oleg", "A1", 4.0),
                new Student("Maria", "C3", 3.6),
                new Student("Petr", "B2", 2.5)
        );

        // 8.Группировка студентов по группе
        Map<String, List<Student>> grouped = studs.stream()
                .collect(Collectors.groupingBy(s -> s.group));
        System.out.println("8. Группы: " + grouped.keySet()); // вывожу только ключи

        // 9.Средний GPA
        double avgGpa = studs.stream()
                .mapToDouble(s -> s.gpa)
                .average()
                .orElse(0.0); // вдруг списое пустой
        System.out.println("9. Средний GPA: " + avgGpa);

        // 10.Первые 3 студента с гпа > 3.5
        List<Student> top3 = studs.stream()
                .filter(s -> s.gpa > 3.5)
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("10. Нашли отличников (штук): " + top3.size());

        // 11.Сколько студентов с гпа > 3.5
        long smartCount = studs.stream()
                .filter(s -> s.gpa > 3.5)
                .count();
        System.out.println("11. Всего с GPA > 3.5: " + smartCount);
    }
}
class Student {
    String name;
    String group;
    double gpa;
    public Student(String name, String group, double gpa) {
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }
}