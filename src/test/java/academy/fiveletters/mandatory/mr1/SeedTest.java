package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.GameSession;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: одинаковый seed обязан давать одинаковое загаданное слово. */
@DisplayName("MR1. Воспроизводимость по seed")
class SeedTest {
    private static final int TEST_MAX_NUM = 2;
    private static final int SEED_QUANTITY = 1000;
    private static final int MIN_DIFFERENT_PERCENTAGE = 50;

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
    @DisplayName("Одинаковый seed даёт одинаковое загаданное слово")
    void sameSeedProducesSameAnswer() {
        for (long seed = 0; seed < SEED_QUANTITY; seed++) {
            var answer1 = GameSession.startGame(dictionary, TEST_MAX_NUM, seed).getAnswer();
            var answer2 = GameSession.startGame(dictionary, TEST_MAX_NUM, seed).getAnswer();

            assertEquals(answer1, answer2, "seed= " + seed);
        }
    }

    @Test
    @DisplayName("Разные seed'ы дают разные слова хотя бы иногда")
    void differentSeedsProduceDifferentAnswers() {
        Set<String> words = new HashSet<>();
        for (long seed = 0; seed < SEED_QUANTITY; seed++) {
            words.add(GameSession.startGame(dictionary, TEST_MAX_NUM, seed).getAnswer());
        }

        assertTrue(
                (int) (words.size() * 100.0 / SEED_QUANTITY) > MIN_DIFFERENT_PERCENTAGE,
                "Разных слов: " + words.size() + " из " + SEED_QUANTITY);
    }
}
