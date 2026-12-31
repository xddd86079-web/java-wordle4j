package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.PrintWriter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordleGameTest {
    private WordleGame game;

    @BeforeEach
    void setUp() {
        PrintWriter log = new PrintWriter(System.out, true);
        WordleDictionary dictionary = new WordleDictionary(List.of("гонец", "герой", "арбуз"), log);
        game = new WordleGame(dictionary, log, "герой");
    }

    @Test
    void newGameHasSixAttempts() {
        assertEquals(6, game.getRemainingAttempts());
        assertFalse(game.isGameOver());
    }

    @Test
    void checksLettersAndCountsDuplicates() {
        assertEquals("+^-^-", WordleGame.compareWords("герой", "гонец"));
        assertEquals("+--++", WordleGame.compareWords("кошка", "каска"));
    }

    @Test
    void wrongLengthDoesNotSpendAttempt() {
        try {
            game.makeMove("кот");
            fail("Ожидалась ошибка формата");
        } catch (WordleGameException e) {
            assertEquals(6, game.getRemainingAttempts());
        }
    }

    @Test
    void unknownWordDoesNotSpendAttempt() throws WordleGameException {
        try {
            game.makeMove("банан");
            fail("Ожидалось исключение WordNotFoundInDictionary");
        } catch (WordNotFoundInDictionary e) {
            assertEquals(6, game.getRemainingAttempts());
        }
    }

    @Test
    void findsHintFromFeedback() throws WordleGameException {
        assertEquals("гонец", game.getHint());
        assertEquals("+^-^-", game.makeMove(game.getHint()));
        assertEquals(5, game.getRemainingAttempts());
        assertEquals("герой", game.getHint());
        assertEquals("+++++", game.makeMove(game.getHint()));
        assertTrue(game.isWon());
        assertTrue(game.isGameOver());
    }

    @Test
    void losesAfterSixValidGuesses() throws WordleGameException {
        for (int i = 0; i < 6; i++) {
            game.makeMove("арбуз");
        }
        assertEquals(0, game.getRemainingAttempts());
        assertTrue(game.isGameOver());
        assertFalse(game.isWon());
    }

    @Test
    void winsOnLastAttemptAndRejectsFurtherMoves() throws WordleGameException {
        for (int i = 0; i < 5; i++) {
            game.makeMove("гонец");
        }
        game.makeMove("ГЕРОЙ");
        assertTrue(game.isWon());
        assertEquals(0, game.getRemainingAttempts());
        try {
            game.makeMove("герой");
            fail("Игра уже завершена");
        } catch (IllegalStateException e) {
            assertEquals(0, game.getRemainingAttempts());
        }
    }

    @Test
    void invalidCharactersDoNotSpendAttempts() {
        for (String input : List.of("12345", "hello", "кошка!", "а-б-в")) {
            try {
                game.makeMove(input);
                fail("Недопустимый ввод: " + input);
            } catch (WordleGameException e) {
                assertFalse(e instanceof WordNotFoundInDictionary);
                assertEquals(6, game.getRemainingAttempts());
            }
        }
    }

    @Test
    void hintsRespectAllPreviousGuesses() throws WordleGameException {
        PrintWriter log = new PrintWriter(System.out, true);
        WordleDictionary words = new WordleDictionary(List.of("кошка", "каска", "маска", "ласка"), log);
        WordleGame round = new WordleGame(words, log, "ласка");
        round.makeMove("кошка");
        round.makeMove("маска");
        assertEquals("ласка", round.getHint());
        round.makeMove(round.getHint());
        assertTrue(round.isWon());
    }
}
