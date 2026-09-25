package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

import academy.fiveletters.dictionary.GameDictionary;
import academy.fiveletters.model.GameSession;
import academy.fiveletters.service.GameService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** Обязательные тесты: валидация ввода. */
@DisplayName("MR2. Валидация ввода")
class GuessValidationTest {
    private static final int TEST_MAX_ATTEMPTS = 6;

    GameDictionary dictionary = new GameDictionary();
    GameService service = new GameService();

    @ParameterizedTest
    @ValueSource(strings = {"дом", "домики", ""})
    @DisplayName("Слово не из 5 букв отклоняется: \"{0}\"")
    void wordOfWrongLengthIsRejected(String guess) {
        GameSession session = new GameSession(dictionary.get(0), TEST_MAX_ATTEMPTS);

        assertThrowsExactly(IllegalArgumentException.class, () -> service.applyGuess(session, guess));
    }

    @ParameterizedTest
    @ValueSource(strings = {"дом12", "дом!!", "до ма"})
    @DisplayName("Ввод с не-буквами отклоняется: \"{0}\"")
    void nonLetterInputIsRejected(String guess) {
        GameSession session = new GameSession(dictionary.get(0), TEST_MAX_ATTEMPTS);

        assertThrowsExactly(IllegalArgumentException.class, () -> service.applyGuess(session, guess));
    }

    @Test
    @DisplayName("Слово, которого нет в словаре, отклоняется")
    void wordOutsideDictionaryIsRejected() {
        GameSession session = new GameSession(dictionary.get(0), TEST_MAX_ATTEMPTS);

        String wordNotInDictionary = "ооооо";

        assertThrowsExactly(IllegalArgumentException.class, () -> service.applyGuess(session, wordNotInDictionary));
    }

    @Test
    @DisplayName("Некорректный ввод не тратит попытку")
    void invalidInputDoesNotConsumeAttempt() {
        GameSession session = new GameSession(dictionary.get(0), TEST_MAX_ATTEMPTS);

        int usedAttemptsBefore = session.getAttemptsUsed();

        String wordNotInDictionary = "ооооо";

        try {
            service.applyGuess(session, wordNotInDictionary);
        } catch (IllegalArgumentException e) {
            assertEquals(usedAttemptsBefore, session.getAttemptsUsed());
        }
    }

    @Test
    @DisplayName("Ввод не зависит от регистра: \"ОЗЕРО\" и \"озеро\" обрабатываются одинаково")
    void inputIsCaseInsensitive() {
        GameSession session = new GameSession(dictionary.get(0), TEST_MAX_ATTEMPTS);

        service.applyGuess(session, "ОЗЕРО");
        service.applyGuess(session, "озеро");

        assertEquals(
                session.getAttemptsHistory().get(0),
                session.getAttemptsHistory().get(1));
    }
}
