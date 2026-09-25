package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.dictionary.GameDictionary;
import academy.fiveletters.model.GameSession;
import academy.fiveletters.model.GameStatus;
import academy.fiveletters.service.GameService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: завершение партии. */
@DisplayName("MR2. Победа и поражение")
class GameOutcomeTest {
    private static final int TEST_MAX_ATTEMPTS = 6;
    private static final int TEST_ANSWER_IDX = 0;
    private static final int WRONG_GUESS_IDX = 1;

    private final GameDictionary dictionary = new GameDictionary();
    private final GameService service = new GameService();

    @Test
    @DisplayName("Угаданное слово переводит сессию в статус WIN")
    void correctGuessWinsTheGame() {
        GameSession session = new GameSession(dictionary.get(TEST_ANSWER_IDX), TEST_MAX_ATTEMPTS);

        String answer = session.getAnswer();

        GameStatus status = service.applyGuess(session, answer).gameStatus();

        assertEquals(GameStatus.WIN, status);
    }

    @Test
    @DisplayName("После 6 неудачных попыток сессия переходит в статус LOSE")
    void sixFailedAttemptsLoseTheGame() {
        GameSession session = new GameSession(dictionary.get(TEST_ANSWER_IDX), TEST_MAX_ATTEMPTS);

        String wrongAnswer = dictionary.get(WRONG_GUESS_IDX);

        GameStatus status = null;
        for (int i = 0; i < TEST_MAX_ATTEMPTS; i++) {
            status = service.applyGuess(session, wrongAnswer).gameStatus();
        }

        assertEquals(TEST_MAX_ATTEMPTS, session.getAttemptsUsed());
        assertEquals(GameStatus.LOSE, status);
    }

    @Test
    @DisplayName("При поражении показывается загаданное слово")
    void answerIsRevealedOnLoss() {
        GameSession session = new GameSession(dictionary.get(TEST_ANSWER_IDX), TEST_MAX_ATTEMPTS);

        String wrongAnswer = dictionary.get(WRONG_GUESS_IDX);

        for (int i = 0; i < TEST_MAX_ATTEMPTS; i++) {
            service.applyGuess(session, wrongAnswer);
        }

        assertEquals(GameStatus.LOSE, session.getStatus());
        assertTrue(service.getStatusMessage(session).contains(session.getAnswer()));
    }

    @Test
    @DisplayName("Завершённая партия больше не принимает попытки")
    void finishedGameRejectsFurtherGuesses() {
        GameSession session = new GameSession(dictionary.get(TEST_ANSWER_IDX), TEST_MAX_ATTEMPTS);

        String wrongAnswer = dictionary.get(WRONG_GUESS_IDX);

        for (int i = 0; i < TEST_MAX_ATTEMPTS; i++) {
            service.applyGuess(session, wrongAnswer);
        }

        assertThrowsExactly(IllegalStateException.class, () -> service.applyGuess(session, wrongAnswer));
    }
}
