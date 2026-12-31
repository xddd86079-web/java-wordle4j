package ru.yandex.practicum;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Wordle {
    public static void main(String[] args) {
        String filename = args.length == 0 ? "words_ru.txt" : args[0];
        try (PrintWriter log = new PrintWriter("game.log", StandardCharsets.UTF_8);
             Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            try {
                WordleDictionary dictionary = new WordleDictionaryLoader(log).load(filename);
                play(new WordleGame(dictionary, log), input, System.out);
            } catch (Exception e) {
                e.printStackTrace(log);
                System.out.println("Игра остановлена. Подробности в game.log.");
            }
        } catch (IOException e) {
            System.out.println("Не удалось открыть журнал игры.");
        }
    }

    static void play(WordleGame game, Scanner input, PrintStream output) {
        output.println("Угадай слово из пяти букв за шесть попыток. Enter без слова просит подсказку.");
        while (!game.isGameOver()) {
            output.println("Осталось попыток: " + game.getRemainingAttempts() + ". Введи слово:");
            if (!input.hasNextLine()) {
                output.println("Ввод завершён.");
                break;
            }

            String guess = input.nextLine().strip();
            if (guess.isEmpty()) {
                guess = game.getHint();
                output.println("Подсказка: " + guess);
            }

            try {
                output.println(game.makeMove(guess));
            } catch (WordleGameException e) {
                output.println(e.getMessage());
            }
        }
        if (game.isGameOver()) {
            output.println(game.isWon() ? "Ты угадала!" : "Попытки закончились.");
        }
        output.println("Загаданное слово: " + game.getSecretWord());
    }
}
