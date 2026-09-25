package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import academy.fiveletters.model.GameSession;
import academy.fiveletters.model.GameStatus;
import academy.fiveletters.model.GuessResult;
import academy.fiveletters.service.GameService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: раскраска букв. */
@DisplayName("MR2. Проверка букв")
class LetterMatchingTest {
    private static final int TEST_MAX_ATTEMPTS = 6;

    private final GameService service = new GameService();

    @Test
    @DisplayName("Базовый случай: загадано \"озеро\", ввод \"арбуз\" -> ❌🟡❌❌🟡")
    void basicCase() {
        GameSession session = new GameSession("озеро", TEST_MAX_ATTEMPTS);
        GuessResult result = service.applyGuess(session, "арбуз");

        assertEquals("❌🟡❌❌🟡", result.getMarkString());
    }

    @Test
    @DisplayName("Полное совпадение: загадано \"озеро\", ввод \"озеро\" -> ✅✅✅✅✅")
    void exactMatch() {
        GameSession session = new GameSession("озеро", TEST_MAX_ATTEMPTS);
        GuessResult result = service.applyGuess(session, "озеро");

        assertEquals("✅✅✅✅✅", result.getMarkString());
    }

    @Test
    @DisplayName("Повторяющиеся буквы: загадано \"сорок\", ввод \"оооом\" -> ❌✅❌✅❌")
    void repeatedLettersAreNotDoubleCounted() {
        GuessResult result = new GuessResult("оооом", service.letterMarker("сорок", "оооом"), GameStatus.IN_PROGRESS);

        assertEquals("❌✅❌✅❌", result.getMarkString());
    }

    @Test
    @DisplayName("Ни одна буква не подошла: все позиции ❌")
    void noMatchingLetters() {
        GameSession session = new GameSession("озеро", TEST_MAX_ATTEMPTS);
        GuessResult result = service.applyGuess(session, "табак");

        assertEquals("❌❌❌❌❌", result.getMarkString());
    }
}
