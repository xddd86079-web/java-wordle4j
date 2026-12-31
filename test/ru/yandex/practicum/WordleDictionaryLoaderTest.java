package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryLoaderTest {
    @TempDir
    Path tempDir;

    private WordleDictionaryLoader loader;

    @BeforeEach
    void setUp() {
        loader = new WordleDictionaryLoader(new PrintWriter(System.out, true));
    }

    @Test
    void loadsAndFiltersWords() throws IOException {
        Path file = tempDir.resolve("words.txt");
        Files.write(file, List.of("кот", "кошка", "арбуз", "машина"));
        WordleDictionary dictionary = loader.load(file.toString());
        assertEquals(2, dictionary.size());
        assertTrue(dictionary.contains("кошка"));
        assertTrue(dictionary.contains("арбуз"));
    }

    @Test
    void rejectsEmptyFile() throws IOException {
        Path file = Files.createFile(tempDir.resolve("empty.txt"));
        checkNoSuitableWords(file);
    }

    @Test
    void rejectsFileWithoutSuitableWords() throws IOException {
        Path file = tempDir.resolve("short.txt");
        Files.write(file, List.of("кот", "дом", "машина"));
        checkNoSuitableWords(file);
    }

    @Test
    void rejectsMissingFile() throws IOException {
        Path file = tempDir.resolve("missing.txt");
        try {
            loader.load(file.toString());
            fail("Ожидалось исключение FileNotFoundException");
        } catch (FileNotFoundException e) {
            assertFalse(Files.exists(file));
        }
    }

    @Test
    void readsAndNormalizesUtf8() throws IOException {
        Path file = tempDir.resolve("words.txt");
        Files.write(file, List.of("КОШКА", "ПОЛЁТ"));
        WordleDictionary dictionary = loader.load(file.toString());
        assertEquals("кошка", dictionary.getWord(0));
        assertEquals("полет", dictionary.getWord(1));
    }

    private void checkNoSuitableWords(Path file) {
        try {
            loader.load(file.toString());
            fail("Ожидалось исключение IOException");
        } catch (IOException e) {
            assertEquals("Словарь не содержит подходящих слов", e.getMessage());
        }
    }
}
