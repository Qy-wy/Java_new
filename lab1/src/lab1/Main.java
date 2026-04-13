package lab1;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        NumberReader reader = new NumberReader();

        Path path = Path.of("D:/java/lab1/numbers.txt");

        if (!Files.exists(path)) {
            System.out.println("Файл не найден. Создаю тестовый файл: " + path);

            try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(path))) {

                writer.println("en_US 1,234.56");
                writer.println("de_DE 1.234,56");
                writer.println("fr_FR 1234,56");
                writer.println("be_BY 1234,56");
                writer.println("ru_RU 1234,56");

                System.out.println("Тестовый файл успешно создан.");

            } catch (IOException e) {
                System.err.println("Ошибка при создании тестового файла: " + e.getMessage());
                return;
            }
        }

        try {
            var numbers = reader.readNumbers(path);

            double sum = 0;
            for (double d : numbers) {
                sum += d;
            }

            double avg = numbers.isEmpty() ? 0 : sum / numbers.size();

            System.out.println("Сумма: " + sum);
            System.out.println("Среднее: " + avg);

        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден: " + e.getMessage());
        } catch (MyException e) {
            System.err.println("Ошибка данных: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        }
    }
}
