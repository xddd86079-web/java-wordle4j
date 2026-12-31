package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleDictionaryTest {
    private final PrintWriter log = new PrintWriter(System.out, true);
    private WordleDictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = new WordleDictionary(List.of("КОШКА", "арбуз", "полёт", "кот", "машина", "hello"), log);
    }

    @Test
    void keepsOnlyFiveRussianLetters() {
        assertEquals(3, dictionary.size());
        assertFalse(dictionary.contains("кот"));
        assertFalse(dictionary.contains("машина"));
        assertFalse(dictionary.contains("hello"));
    }

    @Test
    void normalizesStoredWordsAndLookups() {
        assertEquals("кошка", dictionary.getWord(0));
        assertEquals("полет", dictionary.getWord(2));
        assertTrue(dictionary.contains("ПОЛЁТ"));
        assertFalse(dictionary.contains("банан"));
    }

    @Test
    void detectsEmptyDictionaries() {
        assertTrue(new WordleDictionary(List.of(), log).isEmpty());
        assertTrue(new WordleDictionary(List.of("кот", "дом"), log).isEmpty());
        assertFalse(dictionary.isEmpty());
    }

    @Test
    void returnsWordFromDictionary() {
        assertTrue(List.of("кошка", "арбуз", "полет").contains(dictionary.getRandomWord()));
    }
}
