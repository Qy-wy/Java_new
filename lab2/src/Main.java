import java.io.*;
import java.util.*;

public class Main {
    public static void doTask(String inputPath, String outputPath, int taskNumber) {
        List<String> input = new ArrayList<>();

        try (BufferedReader inputReader = new BufferedReader(new FileReader(inputPath))) {
            String line;
            while ((line = inputReader.readLine()) != null) {
                input.add(line);
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения входного файла: " + e.getMessage());
        }

        try (PrintWriter writer = new PrintWriter(new BufferedWriter(new FileWriter(outputPath)))) {
            switch (taskNumber) {
                case 1 -> task1(input, writer, "java");
                case 2 -> task2(input, writer, "плохо", "хорошо");
                case 3 -> task3(input, writer);
                case 4 -> task4(input, writer);
                case 5 -> task5(input, writer);
                case 6 -> task6(input, writer, Arrays.asList("java", "кот", "программирование"));
                case 7 -> task7(input, writer);
                case 8 -> task8(input, writer);
                default -> writer.println("Задание с таким номером не найдено.");
            }
        } catch (IOException e) {
            System.err.println("Ошибка записи в выходной файл: " + e.getMessage());
        }
    }

    public static void task1(List<String> input, PrintWriter writer, String subStr) {
        for (String str : input) {
            String newStr = str.replace(subStr, "");
            writer.println(newStr);
        }
    }

    public static void task2(List<String> input, PrintWriter writer, String subStr1, String subStr2) {
        for (String str : input) {
            String newStr = str.replace(subStr1, subStr2);
            writer.println(newStr);
        }
    }

    public static void task3(List<String> input, PrintWriter writer) {
        String vowels = "AEIOUYaeiouyАЕЁИОУЫЭЮЯаеёиоуыэюя";
        for (String str : input) {
            String[] words = str.split(" ");

            for (String word : words) {
                if (!word.isEmpty() && vowels.indexOf(word.charAt(0)) != -1) {
                    writer.print(word + " ");
                }
            }

            writer.println();
        }
    }

    public static void task4(List<String> input, PrintWriter writer) {
        List<String> allWords = new ArrayList<>();

        for (String str : input) {
            String[] words = str.split(" ");
            for (String word : words) {
                if (!word.isEmpty()) {
                    allWords.add(word);
                }
            }
        }

        for (int i = 0; i < allWords.size() - 1; i++) {

            String word1 = allWords.get(i);
            String word2 = allWords.get(i + 1);

            if (!word1.isEmpty() && !word2.isEmpty()) {
                char lastChar = Character.toLowerCase(word1.charAt(word1.length() - 1));
                char firstChar = Character.toLowerCase(word2.charAt(0));

                if (lastChar == firstChar) {
                    writer.println(word1 + " " + word2);
                }
            }
        }
    }

    public static void task5(List<String> input, PrintWriter writer) {
        for (String str : input) {
            int maxNumLength = 0;
            int currentNumLength = 0;
            int index = 0;
            String seq;

            for (int i = 0; i < str.length(); ++i) {
                char ch = str.charAt(i);

                if (Character.isDigit(ch)) {
                    currentNumLength++;

                    if (currentNumLength > maxNumLength) {
                        maxNumLength = currentNumLength;
                        index = i;
                    }
                } else {
                    currentNumLength = 0;
                }
            }

            if (maxNumLength == 0) {
                writer.println("В этой строке не было цифр");
            } else {
                seq = str.substring(index - maxNumLength + 1, index + 1);
                writer.println(seq);
            }
        }
    }

    public static void task6(List<String> input, PrintWriter writer, List<String> list) {
        Map<String, Integer> freqMap = new HashMap<>();

        for (String word : list) {
            freqMap.put(word, 0);
        }

        for (String str : input) {
            String[] words = str.toLowerCase().split(" ");

            for (String word : words) {
                if (freqMap.containsKey(word)) {
                    freqMap.put(word, freqMap.get(word) + 1);
                }
            }
        }

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(freqMap.entrySet());
        entries.sort(Map.Entry.comparingByValue());

        for (Map.Entry<String, Integer> entry : entries) {
            writer.println(entry.getKey() + ": " + entry.getValue());
        }

        //TODO replace with linkedHashMap
    }

    public static void task7(List<String> input, PrintWriter writer) {
        for (String str : input) {
            String[] words = str.split(" ");

            for (String word : words) {
                if (!word.isEmpty()) {
                    String newWord = Character.toUpperCase(word.charAt(0)) + word.substring(1);
                    writer.print(newWord + " ");
                }
            }

            writer.println();
        }
    }

    public static void task8(List<String> input, PrintWriter writer) {
        Map<String, Integer> wordMap = new HashMap<>();
        Map<Character, Integer> letterMap = new HashMap<>();

        for (String str : input) {
            str = str.toLowerCase();

            for (int i = 0; i < str.length(); i++) {
                char c = str.charAt(i);
                if (Character.isLetter(c)) {
                    letterMap.put(c, letterMap.getOrDefault(c, 0) + 1);
                }
            }

            String[] words = str.split(" ");

            for (String w : words) {
                if (!w.isEmpty()) {
                    wordMap.put(w, wordMap.getOrDefault(w, 0) + 1);
                }
            }
        }

        writer.println("         Частота повторяемости букв         ");
        for (Map.Entry<Character, Integer> entry : letterMap.entrySet()) {
            writer.println("'" + entry.getKey() + "': " + entry.getValue());
        }

        writer.println("\n       Частота повторяемости слов         ");
        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            writer.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        String inputPath = null;
        String outputPath = null;
        int taskNumber = 1;

        if (args.length >= 2) {
            inputPath = args[0];
            outputPath = args[1];
            if (args.length >= 3) {
                taskNumber = Integer.parseInt(args[2]);
            }
        } else {
            String configFile = "config.txt";
            try (BufferedReader configReader = new BufferedReader(new FileReader(configFile))) {
                inputPath = configReader.readLine();
                outputPath = configReader.readLine();
                String taskNum = configReader.readLine();

                if (taskNum != null) {
                    taskNumber = Integer.parseInt(taskNum);
                }

                if (inputPath == null || outputPath == null) {
                    throw new IOException("Файл конфигурации пуст");
                }
            } catch (FileNotFoundException e) {
                System.err.println("Файл не найден: " + e.getMessage());
            } catch (IOException e) {
                System.err.println("Ошибка при чтении файла конфигурации: " + e.getMessage());
            }
        }

        doTask(inputPath, outputPath, taskNumber);

        // Доп задание(сериализация)
        DtoForSerialization obj1 = new DtoForSerialization("svhas", "dfjkkr");
        DtoForSerialization obj2 = new DtoForSerialization("укупкупкпуsvhas", "укпаукпdfjkkr");


        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("serializ2.txt"))){
            DtoComplexSerializ obj = new DtoComplexSerializ(obj1, obj2);
            out.writeObject(obj);
        } catch (IOException e) {
            System.err.println("Ошибка сериализации: " + e.getMessage());
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("serializ2.txt"))){
            DtoComplexSerializ desObj = (DtoComplexSerializ) in.readObject();
            DtoComplexSerializ desObj2 = (DtoComplexSerializ) in.readObject();
            System.out.println(desObj);
            System.out.println(desObj2);
        } catch (Exception e) {
            System.err.println("Ошибка deсериализации: " + e.getMessage());
        }
    }
}
