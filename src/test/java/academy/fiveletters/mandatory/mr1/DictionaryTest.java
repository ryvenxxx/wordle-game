package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.GameSession;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: словарь. */
@DisplayName("MR1. Словарь")
class DictionaryTest {
    private static final int MIN_DICTIONARY_SIZE = 50;
    private static final int WORD_LENGTH = 5;
    private static final int TEST_MAX_NUM = 2;
    private static final long TEST_SEED = 3L;

    static List<String> dictionary;

    @BeforeAll
    public static void setDictionary() throws IOException {
        Path dictionaryPath = Path.of("src/main/resources/dictionary.txt");
        try (var reader = new BufferedReader(Files.newBufferedReader(dictionaryPath))) {
            dictionary = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.strip();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    dictionary.add(line);
                }
            }
        }
    }

    @Test
    @DisplayName("Словарь содержит не меньше 50 слов")
    void dictionaryContainsAtLeastFiftyWords() {
        assertTrue(dictionary.size() >= MIN_DICTIONARY_SIZE);
    }

    @Test
    @DisplayName("Все слова словаря состоят ровно из 5 букв")
    void allWordsAreExactlyFiveLettersLong() {
        for (String word : dictionary) {
            assertEquals(WORD_LENGTH, word.length());
        }
    }

    @Test
    @DisplayName("Пустой словарь приводит к ошибке, а не к запуску игры без слова")
    void emptyDictionaryIsRejected() {
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> GameSession.startGame(new ArrayList<>(), TEST_MAX_NUM, TEST_SEED));
    }
}
