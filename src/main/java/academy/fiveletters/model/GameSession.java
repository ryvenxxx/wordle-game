package academy.fiveletters.model;

import academy.fiveletters.dictionary.GameDictionary;
import java.util.ArrayList;
import java.util.List;

public class GameSession {
    public static final int DEFAULT_MAX_ATTEMPTS = 6;

    private final String answer;
    private final int maxAttempts;
    private int attemptsUsed;
    private List<String> attemptsHistory;
    private GameStatus status;
    private GameDictionary dictionary;

    // Default Dictionary
    public GameSession(String answer, int maxAttempts) {
        this(answer, maxAttempts, new GameDictionary());
    }

    public GameSession(String answer, int maxAttempts, GameDictionary dictionary) {
        if (maxAttempts <= 0) {
            throw new IllegalArgumentException("maxAttempts должно быть больше 0");
        }

        this.answer = answer;
        this.maxAttempts = maxAttempts;
        this.dictionary = dictionary;
        this.attemptsUsed = 0;
        this.attemptsHistory = new ArrayList<>();
        this.status = GameStatus.IN_PROGRESS;
    }

    public void makeAttempt(String guess, boolean solved) {
        attemptsHistory.add(guess);
        attemptsUsed++;

        if (solved) {
            status = GameStatus.WIN;
        } else if (attemptsUsed >= maxAttempts) {
            status = GameStatus.LOSE;
        }
    }

    public String getAnswer() {
        return answer;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    public List<String> getAttemptsHistory() {
        return attemptsHistory;
    }

    public GameStatus getStatus() {
        return status;
    }

    public GameDictionary getDictionary() {
        return dictionary;
    }
}
