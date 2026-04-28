import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Main {
    static class Result {
        int position;
        long timeNano;
        long iterations;
        Result(int position, long timeNano, long iterations) {
            this.position = position;
            this.timeNano = timeNano;
            this.iterations = iterations;
        }
    }
    public static void main(String[] args) {
        Random random = new Random();
        int testCount = 75;
        int minSize = 100;
        int maxSize = 10000;
        System.out.println("№;Размер текста;Размер слова;Позиция;Время наносек;Итерации");
        for (int test = 1; test <= testCount; test++) {
            int textSize = minSize + (maxSize - minSize) * test / testCount;
            int wordSize = 5 + random.nextInt(16);
            String word = generateString(wordSize, random);
            String text = generateString(textSize, random);
            if (test % 2 == 0 && textSize > wordSize) {
                int insertPosition = random.nextInt(textSize - wordSize);
                text = text.substring(0, insertPosition)
                        + word
                        + text.substring(insertPosition + wordSize);
            }
            long startTime = System.nanoTime();
            Result result = findString(text, word);
            long stopTime = System.nanoTime();
            result.timeNano = stopTime - startTime;
            System.out.println(
                    test + ";" +
                            textSize + ";" +
                            wordSize + ";" +
                            result.position + ";" +
                            result.timeNano + ";" +
                            result.iterations
            );
        }
    }
    public static String generateString(int size, Random random) {
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < size; i++) {
            builder.append(alphabet.charAt(random.nextInt(alphabet.length())));
        }
        return builder.toString();
    }

    public static Result findString(String sentence, String word) {
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < word.length() - 1; i++) {
            map.put(word.charAt(i), word.length() - 1 - i);
        }
        map.put(word.charAt(word.length() - 1), word.length() - 1);
        int index = 0;
        int wordPointer = word.length() - 1;
        long iterations = 0;
        while (wordPointer >= 0) {
            iterations++;
            if (index + wordPointer >= sentence.length()) {
                break;
            }
            if (sentence.charAt(index + wordPointer) == word.charAt(wordPointer)) {
                wordPointer--;
            } else {
                Character currentChar = sentence.charAt(wordPointer + index);
                if (map.get(currentChar) == null) {
                    index += word.length();
                } else {
                    index += map.get(currentChar);
                }
                wordPointer = word.length() - 1;
            }
        }
        if (wordPointer == -1) {
            return new Result(index, 0, iterations);
        } else {
            return new Result(-1, 0, iterations);
        }
    }
}