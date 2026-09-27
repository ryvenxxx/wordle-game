package academy.fiveletters.dictionary;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class GameDictionary {
    public static final int WORD_LENGTH = 5;
    public static final int MIN_WORDS = 50;

    private final List<String> dictionary;

    public GameDictionary(Path path) {
        dictionary = load(path);
    }

    public GameDictionary() {
        this(Path.of("src/main/resources/dictionary.txt"));
    }

    private static List<String> load(Path path) {
        List<String> dict = new ArrayList<>();

        try (var reader = new BufferedReader(Files.newBufferedReader(path))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.strip();
                if (!line.isEmpty() && !line.startsWith("#")) {

                    if (line.length() != WORD_LENGTH) {
                        throw new IllegalArgumentException("Слово должно состоять из 5 букв");
                    }

                    dict.add(line);
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Не удалось прочитать словарь", e);
        }

        if (dict.isEmpty()) {
            throw new IllegalArgumentException("Словарь не должен быть пустой");
        }

        if (dict.size() < MIN_WORDS) {
            throw new IllegalArgumentException("Словарь должен содержать минимум " + MIN_WORDS + " слов");
        }

        return List.copyOf(dict);
    }

    public boolean contains(String word) {
        return dictionary.contains(word);
    }

    public String get(int idx) {
        return dictionary.get(idx);
    }

    public int size() {
        return dictionary.size();
    }

    public List<String> getList() {
        return List.copyOf(dictionary);
    }
}
