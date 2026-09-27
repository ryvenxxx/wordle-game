package academy.fiveletters.mandatory.mr3;

import static org.assertj.core.api.Assertions.assertThat;

import academy.fiveletters.support.CliRunner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: меню и режим автопроверки. */
@DisplayName("MR3. Меню и детерминированный режим")
class MenuTest {

    private static final String ANSWER = "озеро";
    private static final String WRONG_GUESS = "арбуз";
    private static final String OTHER_WRONG_GUESS = "табак";
    public static final String SEED = "42232322";
    private static final String NEW_GAME = "1";
    private static final String EXIT = "2";

    @Test
    @DisplayName("Некорректный пункт меню не роняет программу")
    void invalidMenuChoiceDoesNotCrash() {
        var stdin = String.join("\n", "123", EXIT, "\n");
        var result = CliRunner.runWithInput(stdin);

        assertThat(result.exitCode())
                .as("После некорректного пункта программа должна была выйти по пункту 2")
                .isZero();
        assertThat(result.stderr()).as("В stderr не должно быть ошибок").doesNotContain("Exception");
        assertThat(result.stdout())
                .as("Программа должна сообщить о неизвестном пункте и вернуться в меню")
                .contains("Неизвестный пункт меню")
                .containsSubsequence("Неизвестный пункт меню", "1. Новая игра");
    }

    @Test
    @DisplayName("Можно сыграть несколько партий подряд без перезапуска")
    void severalGamesInARow() {
        var stdin = String.join(
                        "\n",
                        WRONG_GUESS,
                        ANSWER,
                        NEW_GAME,
                        WRONG_GUESS,
                        WRONG_GUESS,
                        WRONG_GUESS,
                        WRONG_GUESS,
                        WRONG_GUESS,
                        WRONG_GUESS,
                        EXIT)
                + "\n";
        var result = CliRunner.runWithInput(stdin, "check", "--answer", ANSWER);

        assertThat(result.exitCode()).as("Обе партии должны завершиться штатно").isZero();
        assertThat(occurrencesOf(result.stdout(), "Осталось попыток: 5"))
                .as("Вторая партия должна начаться с шести попыток, а не продолжить счёт первой")
                .isEqualTo(2);
        assertThat(result.stdout()).as("Сообщение должно выйти при выходе").contains("До встречи!");
    }

    @Test
    @DisplayName("Детерминированный режим даёт предсказуемый вывод для автопроверки")
    void deterministicModeProducesPredictableOutput() {
        // Первый способ
        var first = CliRunner.run("check", "--answer", ANSWER, "--guess", WRONG_GUESS);
        var second = CliRunner.run("check", "--answer", ANSWER, "--guess", WRONG_GUESS);

        assertThat(first.exitCode()).as("Программа должна завершиться штатно").isZero();
        assertThat(first.stdout())
                .as("Автопроверка должна печатать разметку букв и само слово")
                .contains("❌🟡❌❌🟡")
                .contains(WRONG_GUESS);
        assertThat(second.stdout())
                .as("Одинаковые аргументы обязаны давать одинаковый вывод")
                .isEqualTo(first.stdout());

        // Второй способ
        var third = CliRunner.run("check", "--seed", SEED, EXIT);

        assertThat(third.exitCode())
                .as("Запуск без значения ключа должен завершиться с ненулевым кодом")
                .isNotZero();
        assertThat(third.stdout())
                .as("Партия не должна начинаться: stdout пустой")
                .doesNotContain("Слово загадано");
    }

    private static int occurrencesOf(String text, String fragment) {
        int count = 0;
        int index = text.indexOf(fragment);
        while (index >= 0) {
            count++;
            index = text.indexOf(fragment, index + fragment.length());
        }
        return count;
    }
}
