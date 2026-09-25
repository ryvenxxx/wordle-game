package academy.fiveletters.model;

import java.util.ArrayList;
import java.util.List;

public class GameSession {
    private final String answer;
    private final int maxAttempts;
    private int attemptsUsed;
    private List<String> attemptsHistory;
    private GameStatus status;

    public GameSession(String answer, int maxAttempts) {
        if (maxAttempts <= 0) {
            throw new IllegalArgumentException("maxAttempts должно быть больше 0");
        }

        this.answer = answer;
        this.maxAttempts = maxAttempts;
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
}
