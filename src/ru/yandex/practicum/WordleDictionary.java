package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;

public class WordleDictionary {
    private final List<String> words;
    private final Set<String> lookup;
    private final Random random = new Random();

    public WordleDictionary(List<String> words, PrintWriter log) {
        this.words = new ArrayList<>();
        lookup = new HashSet<>();
        for (String word : words) {
            String normalized = normalizeWord(word);
            if (isFiveRussianLetters(normalized) && lookup.add(normalized)) {
                this.words.add(normalized);
            }
        }
        log.println("Уникальных слов после фильтрации: " + size());
    }

    public static String normalizeWord(String word) {
        return word.strip().toLowerCase(Locale.ROOT).replace('ё', 'е');
    }

    static boolean isFiveRussianLetters(String word) {
        if (word.length() != 5) {
            return false;
        }
        for (int i = 0; i < word.length(); i++) {
            char letter = word.charAt(i);
            if (letter < 'а' || letter > 'я') {
                return false;
            }
        }
        return true;
    }

    public boolean contains(String word) {
        return lookup.contains(normalizeWord(word));
    }

    public int size() {
        return words.size();
    }

    public boolean isEmpty() {
        return words.isEmpty();
    }

    public String getWord(int index) {
        return words.get(index);
    }

    public String getRandomWord() {
        if (isEmpty()) {
            throw new IllegalStateException("Словарь пуст");
        }
        return words.get(random.nextInt(words.size()));
    }
}
