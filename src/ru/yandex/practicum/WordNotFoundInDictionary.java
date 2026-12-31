package ru.yandex.practicum;

public class WordNotFoundInDictionary extends WordleGameException {
    private static final long serialVersionUID = 1L;

    public WordNotFoundInDictionary(String word) {
        super("Слова «" + word + "» нет в словаре.");
    }
}
