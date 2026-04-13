package lab1;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class NumberReader {
    public List<Double> readNumbers(Path filePath) throws IOException, MyException {
        List<Double> numbers = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(" ", 2);
                if (parts.length != 2) {
                    throw new MyException("Некорректная запись в строке " + lineNumber + ": " + line);
                }

                String localeStr = parts[0].trim();
                String numberStr = parts[1].trim();

                Locale locale;
                String[] loc = localeStr.split("_");

                if (loc.length < 2) {
                    throw new MyException("Некорректный формат локали в строке " + lineNumber);
                }

                locale = new Locale(loc[0], loc[1]);

                boolean valid = false;
                for (Locale l : Locale.getAvailableLocales()) {
                    if (l.getLanguage().equals(loc[0]) && l.getCountry().equals(loc[1])) {
                        valid = true;
                        break;
                    }
                }

                if (!valid) {
                    throw new MyException("Некорректная локаль в строке " + lineNumber + ": " + localeStr);
                }

                NumberFormat nf = NumberFormat.getInstance(locale);
                ParsePosition pos = new ParsePosition(0);
                Number parsed = nf.parse(numberStr, pos);

                if ((parsed == null) || (pos.getIndex() != numberStr.length())) {
                    throw new MyException("Некорректное число в строке " + lineNumber + ": " + numberStr);
                }

                double value = parsed.doubleValue();

                if (Double.isInfinite(value) || Double.isNaN(value)) {
                    throw new MyException("Недопустимое значение числа в строке " + lineNumber);
                }

                numbers.add(value);
            }
        }
        return numbers;
    }
}
