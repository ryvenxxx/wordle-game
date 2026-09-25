package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.dictionary.GameDictionary;
import academy.fiveletters.service.GameService;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: словарь. */
@DisplayName("MR1. Словарь")
class DictionaryTest {
    private static final int TEST_MAX_NUM = 2;
    private static final long TEST_SEED = 3L;

    GameDictionary dictionary = new GameDictionary();

    @Test
    @DisplayName("Словарь содержит не меньше 50 слов")
    void dictionaryContainsAtLeastFiftyWords() {
        assertTrue(dictionary.size() >= GameDictionary.MIN_WORDS);
    }

    @Test
    @DisplayName("Все слова словаря состоят ровно из 5 букв")
    void allWordsAreExactlyFiveLettersLong() {
        for (String word : dictionary.getList()) {
            assertEquals(GameDictionary.WORD_LENGTH, word.length());
        }
    }

    @Test
    @DisplayName("Пустой словарь приводит к ошибке, а не к запуску игры без слова")
    void emptyDictionaryIsRejected() throws IOException {
        Path emptyFile = Files.createTempFile("test", ".txt");
        GameService service = new GameService();

        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> service.startGame(new GameDictionary(emptyFile), TEST_MAX_NUM, TEST_SEED));
    }
}
