package ru.yandex.practicum;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class WordleTest {
    @Test
    void rejectsInvalidInputAndPlaysHintOnEnter() {
        PrintWriter log = new PrintWriter(System.out, true);
        WordleDictionary dictionary = new WordleDictionary(List.of("кошка"), log);
        WordleGame game = new WordleGame(dictionary, log);
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();

        try (Scanner input = new Scanner("кот\n\n");
             PrintStream output = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            Wordle.play(game, input, output);
        }

        String transcript = buffer.toString(StandardCharsets.UTF_8);
        assertTrue(transcript.contains("Введи слово из пяти русских букв."));
        assertTrue(transcript.contains("Подсказка: кошка"));
        assertTrue(transcript.contains("Загаданное слово: кошка"));
        assertEquals(5, game.getRemainingAttempts());
        assertTrue(game.isWon());
    }
}
