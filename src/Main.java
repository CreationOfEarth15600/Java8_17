/*
Задача 1:
Пользователь вводит в консоль дату своего рождения. Программа должна вернуть дату,
когда пользователю исполнится 100 лет. Использовать Date/Time API.
Задача 2:
Используя Predicate среди массива чисел вывести только те, которые являются
положительными.
Задача 3:
Используя Function реализовать лямбду, которая будет принимать в себя строку в
формате “*сумма* BYN”(через пробел, вместо *сумма* вставить любое значение), а
возвращать сумму, переведенную сразу в доллары.
Задача 4:
Используя Consumer реализовать лямбду, которая будет принимать в себя строку в
формате “*сумма* BYN”(через пробел, вместо *сумма* вставить любое значение), а
выводить сумму, переведенную сразу в доллары.
Задача 5:
Используя Supplier написать метод, который будет возвращать введенную с консоли
строку задом наперед
 */

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter date of birth (yyyy-mm-dd): ");
        String dateString = scanner.nextLine();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate date = LocalDate.parse(dateString, formatter);

        if (date.isAfter(LocalDate.now())) {
            System.out.println("Date of birth cannot be in the future!");
            return;
        }

        date = date.plusYears(100);
        System.out.println(date);
        scanner.close();
    }
}

/* Task 2
public class Main {
    public static void main(String[] args) {
        int[] numbers = {15, -100, 600, 155, -33, 43, -242};

        Predicate<Integer> isPositive = num -> num > 0;
        for (int num : numbers) {
            if (isPositive.test(num))
                System.out.println(num);
        }
    }
}
 */

/* Task 3
public class Main {
    private static final double DOLLARTOBYN = 3.04;

    public static void main(String[] args) {
        String countBYN = "2025 BYN";
        Function<String, Double> converter = line -> {
            Double num = Double.parseDouble(line.substring(0, line.length() - 4));
            return num / DOLLARTOBYN;
        };

        System.out.println(converter.apply(countBYN));
    }
}
 */

/* Task 4
public class Main {
    private static final double DOLLARTOBYN = 3.04;

    public static void main(String[] args) {
        String countBYN = "2025 BYN";
        Consumer<String> converter = line -> {
            Double num = Double.parseDouble(line.substring(0, line.length() - 4));
            System.out.println(num / DOLLARTOBYN);
        };

        converter.accept(countBYN);
    }
}
 */

/* Task 5
public class Main {
    public static void main(String[] args) {
        Supplier<String> reverseString = () -> {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter string: ");
            String line = scanner.nextLine();
            scanner.close();
            return new StringBuilder(line).reverse().toString();
        };

        System.out.println(reverseString.get());
    }
}

 */