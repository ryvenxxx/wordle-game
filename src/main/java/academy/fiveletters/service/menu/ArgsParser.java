package academy.fiveletters.service.menu;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

/*
Пример команды:
check --answer "озеро" --guess "абоба"
ИЛИ
check --seed 43
 */
public final class ArgsParser {
    private static final String COMMAND_CHECK = "check";
    private static final String ARG_ANSWER = "--answer";
    private static final String ARG_GUESS = "--guess";
    private static final String ARG_SEED = "--seed";

    @Nullable
    private final String answer;

    @Nullable
    private final String guess;

    @Nullable
    private final Long seed;

    private final boolean isChecked;

    private ArgsParser(@Nullable String answer, @Nullable String guess, @Nullable Long seed, boolean isChecked) {
        this.answer = answer;
        this.guess = guess;
        this.seed = seed;
        this.isChecked = isChecked;
    }

    public static ArgsParser parse(String[] args) {
        if (args.length == 0) {
            return new ArgsParser(null, null, null, false);
        }
        if (!COMMAND_CHECK.equals(args[0])) {
            throw new IllegalArgumentException("Неизвестная команда: " + args[0]);
        }
        if ((args.length - 1) % 2 != 0) {
            throw new IllegalArgumentException(
                    "У каждого аргумента должно быть значение. Было дано:" + String.join(" ", args));
        }

        String answer = null;
        String guess = null;
        Long seed = null;

        for (int i = 1; i < args.length; i += 2) {
            String arg = args[i];
            String value = args[i + 1];

            switch (arg) {
                case ARG_ANSWER -> answer = value;
                case ARG_GUESS -> guess = value;
                case ARG_SEED -> seed = Long.parseLong(value);
                default -> throw new IllegalArgumentException("Неизвестный аргумент: " + arg);
            }
        }
        boolean seedMode = (seed != null);
        boolean answerMode = (answer != null);
        boolean guessMode = (guess != null);

        if (seedMode && (answerMode || guessMode)) {
            throw new IllegalArgumentException(
                    "Нужно указать либо только --seed, либо отдельно --answer или --guess, либо --answer вместе с --guess");
        }

        return new ArgsParser(answer, guess, seed, true);
    }

    public boolean answerIsPresent() {
        return answer != null;
    }

    public boolean guessIsPresent() {
        return guess != null;
    }

    public boolean seedMode() {
        return seed != null;
    }

    public boolean isCheck() {
        return isChecked;
    }

    public long requireSeed() {
        return Objects.requireNonNull(seed);
    }

    public String requireAnswer() {
        return Objects.requireNonNull(answer);
    }

    public String requireGuess() {
        return Objects.requireNonNull(guess);
    }

    //    @Nullable
    //    public String getAnswer() {
    //        return answer;
    //    }
    //
    //    @Nullable
    //    public String getGuess() {
    //        return guess;
    //    }
    //
    //    @Nullable
    //    public Long getSeed() {
    //        return seed;
    //    }
}
