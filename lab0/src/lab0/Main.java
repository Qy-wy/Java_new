package lab0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    // 1
    public static String replaceLetterInText(String text, int k, char symbol) {
        StringBuilder result = new StringBuilder();
        int letterIndex = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isLetter(ch)) {
                letterIndex++;

                if (letterIndex == k) {
                    result.append(symbol);
                } else {
                    result.append(ch);
                }
            } else {
                letterIndex = 0;
                result.append(ch);
            }
        }

        return result.toString();
    }

    // 9
    public static void countWords(String text) {
        String[] words = getStrings(text);

        boolean[] counted = new boolean[words.length];

        for (int i = 0; i < words.length; i++) {
            if (counted[i] || words[i].isEmpty()) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    count++;
                    counted[j] = true;
                }

            }

            System.out.println();
            System.out.println(words[i].toLowerCase() + " — " + count);
        }
    }

    // 13
    public static void printFirstEqualLast(String text) {
        String[] words = getStrings(text);

        List<String> wasAlready = new ArrayList<>();

        for (String s : words) {
            if (s.isEmpty()) continue;

            if (!wasAlready.contains(s)) {
                char[] chword = s.toCharArray();

                if (chword[0] == chword[chword.length - 1]) {
                    wasAlready.add(s);
                    System.out.println(s);
                }
            }
        }
    }

    // 14
    public static void printMinMaxWords(String text) {
        String[] words = text.split("[^\\p{L}]+");
        int minLength = words[0].length();
        int maxLength = 0;
        int currentLength = 0;

        for (String word : words) {
            if (word.isEmpty()) continue;

            currentLength = word.length();

            if (currentLength < minLength) {
                minLength = currentLength;
            } else if (currentLength > maxLength) {
                maxLength = currentLength;
            }
        }

        System.out.print("Слова с минимальным и максимальным количесвом букв: ");
        for (String word : words) {
            if ((word.length() == minLength) || (word.length() == maxLength)) {
                System.out.println(word);
            }
        }
    }

    // 15
    public static void printTelegram(String text, double price) {
        String[] words = text.split("[^\\p{L}]+");

        int count = 0;

        for (String word : words) {
            if (!word.isEmpty()) {
                count++;
            }
        }

        double total = count * price;

        System.out.println("Квитанция об оплате телеграммы");
        System.out.println("Текст телеграммы: " + text);
        System.out.println("Количество слов: " + count);
        System.out.println("Цена за слово: " + price);
        System.out.println("Итого к оплате: " + total);
    }

    // 20
    public static void countPunctuation(String text) {
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (",.!?;:-".indexOf(ch) >= 0) {
                count++;
            }
        }

        System.out.println("Количество знаков препинания: " + count);
    }

    // 30
    public static void printAlphabetically(String text) {
        String[] words = getStrings(text);

        int count = 0;
        for (String word : words) {
            if (!word.isEmpty()) count++;
        }

        String[] cleanWords = new String[count];
       List< String> cleanWords2 = new ArrayList<>();
        int index = 0;
        for (String word : words) {
            if (!word.isEmpty()) {
                cleanWords[index++] = word;
                cleanWords2.add(word);
            }
        }

        Collections.sort(cleanWords2);
        System.out.println(cleanWords2);
        for (int i = 0; i < cleanWords.length - 1; i++) {
            for (int j = 0; j < cleanWords.length - 1 - i; j++) {
                if (cleanWords[j].compareTo(cleanWords[j + 1]) > 0) {
                    String temp = cleanWords[j];
                    cleanWords[j] = cleanWords[j + 1];
                    cleanWords[j + 1] = temp;
                }
            }
        }

        System.out.println("Слова в алфавитном порядке:");
        for (String word : cleanWords) {
            System.out.println(word);
        }
    }

    // 32
    public static void countWord(String text, String word) {
        String[] words = getStrings(text);

        int count = 0;
        String wordLower = word.toLowerCase();

        for (String w : words) {
            if (w.isEmpty()) continue;

            if (w.equals(wordLower)) {
                count++;
            }
        }

        System.out.println(word + "\" встречается в тексте " + count + " раз");
    }

    private static String[] getStrings(String text) {
        return text.toLowerCase().split("[^\\p{L}]+");
    }

    // 4
    public static String insertAfterk(String text, int k, String substr) {
        if (k >= text.length()) {
            return text + substr;
        }

        String before = text.substring(0, k);
        String after = text.substring(k);

        return before + substr + after;
    }

    // 3
    public static String correctText(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if ((ch == 'Р' || ch == 'р') && i + 1 < text.length()) {
                char next = text.charAt(i + 1);

                if (next == 'А' || next == 'а') {
                    if (i + 2 < text.length() && Character.isLetter(text.charAt(i + 2))) {
                        result.append(ch);

                        if (next == 'А') {
                            result.append('О');
                        } else {
                            result.append('о');
                        }

                        i++;
                        continue;
                    }
                }
            }

            result.append(ch);
        }

        return result.toString();
    }

    public static void main(String[] args) {


        String sq = "ololo";
        String s1 = "olo"+"lo";

        StringBuilder stringBuilder= new StringBuilder();
        stringBuilder.append(sq);
        String s2 = stringBuilder.toString();

//        System.out.println(s==s1);
//        System.out.println(s==s2);
//        System.out.println(s1==s2);


        Integer i = 12;
        Integer i1 = 12;

        Integer ii = 1200;
        Integer ii1 = 1200;

        System.out.println(i1==i);
        System.out.println(ii1==ii);

//        StringBuilder sb = new StringBuilder();
//        for (int i = 0; i < Integer.MAX_VALUE; i++) {
//            sb.append('1');
//        }
//
//        sb.append("111");
//        int iii = sb.toString().length();
//        System.out.println(iii);
//
//        int o = Integer.MAX_VALUE;
//        System.out.println(o);
//        o += 100500;
//        System.out.println(o);


        char s = '*';
        double price = 10.5;
        Scanner in = new Scanner(System.in);

        System.out.println("Введите текст:");
        String text = in.nextLine();

        System.out.print("Введите k\n k = ");
        int k = in.nextInt();

        text = replaceLetterInText(text, k, s);
        System.out.print("Новый текст:\n" + text);

//        countWords(text);
//        printFirstEqualLast(text);
//        printMinMaxWords(text);
//        printTelegram(text, price);
//        countPunctuation(text);
        printAlphabetically(text);
        countWord(text, "blabla");
        System.out.println(insertAfterk("cscjkvjejvopk", k, "AAAAAAAAA"));
        text = correctText(text);
        System.out.println(text);
    }
}
