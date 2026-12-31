package ru.yandex.practicum;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class WordleGame {
    private final WordleDictionary dictionary;
    private final PrintWriter log;
    private final String answer;
    private final List<String> candidates = new ArrayList<>();
    private int remainingAttempts = 6;
    private boolean won;

    public WordleGame(WordleDictionary dictionary, PrintWriter log) {
        this(dictionary, log, dictionary.getRandomWord());
    }

    WordleGame(WordleDictionary dictionary, PrintWriter log, String answer) {
        this.dictionary = dictionary;
        this.log = log;
        this.answer = WordleDictionary.normalizeWord(answer);
        if (!dictionary.contains(this.answer)) {
            throw new IllegalArgumentException("Загаданное слово должно быть в словаре");
        }
        for (int i = 0; i < dictionary.size(); i++) {
            candidates.add(dictionary.getWord(i));
        }
    }

    public String makeMove(String input) throws WordleGameException {
        checkGameIsActive();
        String guess = WordleDictionary.normalizeWord(input);
        if (!WordleDictionary.isFiveRussianLetters(guess)) {
            throw new WordleGameException("Введи слово из пяти русских букв.");
        }
        if (!dictionary.contains(guess)) {
            throw new WordNotFoundInDictionary(guess);
        }

        String feedback = compareWords(answer, guess);
        remainingAttempts--;
        won = answer.equals(guess);
        if (!won) {
            Iterator<String> iterator = candidates.iterator();
            while (iterator.hasNext()) {
                String candidate = iterator.next();
                if (!compareWords(candidate, guess).equals(feedback)) {
                    iterator.remove();
                }
            }
            if (candidates.isEmpty()) {
                throw new IllegalStateException("После хода не осталось возможных ответов");
            }
        }
        log.println("Ход: " + guess + ", результат: " + feedback
                + ", осталось попыток: " + remainingAttempts + ", победа: " + won);
        return feedback;
    }

    public String getHint() {
        checkGameIsActive();
        return candidates.get(0);
    }

    static String compareWords(String answer, String guess) {
        char[] result = new char[answer.length()];
        Arrays.fill(result, '-');
        int[] available = new int[32];

        for (int i = 0; i < answer.length(); i++) {
            if (answer.charAt(i) == guess.charAt(i)) {
                result[i] = '+';
            } else {
                available[answer.charAt(i) - 'а']++;
            }
        }

        for (int i = 0; i < guess.length(); i++) {
            int letter = guess.charAt(i) - 'а';
            if (result[i] != '+' && available[letter] > 0) {
                result[i] = '^';
                available[letter]--;
            }
        }

        return new StringBuilder().append(result).toString();
    }

    public int getRemainingAttempts() {
        return remainingAttempts;
    }

    public boolean isWon() {
        return won;
    }

    public boolean isGameOver() {
        return won || remainingAttempts == 0;
    }

    public String getSecretWord() {
        return answer;
    }

    private void checkGameIsActive() {
        if (isGameOver()) {
            throw new IllegalStateException("Игра уже закончилась");
        }
    }
}
