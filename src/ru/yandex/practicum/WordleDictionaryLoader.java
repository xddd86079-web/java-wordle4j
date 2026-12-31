package ru.yandex.practicum;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class WordleDictionaryLoader {
    private final PrintWriter log;

    public WordleDictionaryLoader(PrintWriter log) {
        this.log = log;
    }

    public WordleDictionary load(String filename) throws IOException {
        List<String> words = new ArrayList<>();
        log.println("Загрузка словаря из " + filename);

        try (BufferedReader reader = new BufferedReader(new FileReader(filename, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                words.add(line);
            }
        }

        log.println("Прочитано строк: " + words.size());
        WordleDictionary dictionary = new WordleDictionary(words, log);
        if (dictionary.isEmpty()) {
            throw new IOException("Словарь не содержит подходящих слов");
        }
        return dictionary;
    }
}
