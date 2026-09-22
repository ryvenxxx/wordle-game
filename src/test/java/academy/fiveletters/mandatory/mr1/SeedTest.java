package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import academy.fiveletters.dictionary.GameDictionary;
import academy.fiveletters.service.GameService;

/**
 * Обязательные тесты: одинаковый seed обязан давать одинаковое загаданное слово.
 */
@DisplayName("MR1. Воспроизводимость по seed")
class SeedTest {
    private static final int TEST_MAX_NUM = 2;
    private static final int SEED_QUANTITY = 1000;
    private static final int MIN_DIFFERENT_PERCENTAGE = 50;

    GameDictionary dictionary = new GameDictionary();

    @Test
    @DisplayName("Одинаковый seed даёт одинаковое загаданное слово")
    void sameSeedProducesSameAnswer() {
        GameService service = new GameService();

        for (long seed = 0; seed < SEED_QUANTITY; seed++) {

            var answer1 = service.startGame(dictionary, TEST_MAX_NUM, seed).getAnswer();
            var answer2 = service.startGame(dictionary, TEST_MAX_NUM, seed).getAnswer();

            assertEquals(answer1, answer2, "seed= " + seed);
        }
    }

    @Test
    @DisplayName("Разные seed'ы дают разные слова хотя бы иногда")
    void differentSeedsProduceDifferentAnswers() {
        GameService service = new GameService();

        Set<String> words = new HashSet<>();
        for (long seed = 0; seed < SEED_QUANTITY; seed++) {
            words.add(service.startGame(dictionary, TEST_MAX_NUM, seed).getAnswer());
        }

        assertTrue(
            (int) (words.size() * 100.0 / SEED_QUANTITY) > MIN_DIFFERENT_PERCENTAGE,
            "Разных слов: " + words.size() + " из " + SEED_QUANTITY
        );
    }
}
