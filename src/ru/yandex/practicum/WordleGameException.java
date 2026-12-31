package ru.yandex.practicum;

public class WordleGameException extends Exception {
    private static final long serialVersionUID = 1L;

    public WordleGameException(String message) {
        super(message);
    }
}
