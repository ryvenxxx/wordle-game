package academy.fiveletters;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameSession {
    private static final int WORD_LENGTH = 5;

    private final String answer;
    private final int maxAttempts;
    private int attemptsUsed;
    private List<String> attemptsHistory;
    private Status status;

    public GameSession(String answer, int maxAttempts) {
        if (answer == null || answer.length() != WORD_LENGTH) {
            throw new IllegalArgumentException("Слово должно состоять ровно из 5 букв");
        }
        if (maxAttempts <= 0) {
            throw new IllegalArgumentException("maxAttempts должен быть больше нуля");
        }

        this.answer = answer;
        this.maxAttempts = maxAttempts;
        this.attemptsUsed = 0;
        this.attemptsHistory = new ArrayList<>();
        this.status = Status.IN_PROGRESS;
    }

    public static GameSession startGame(List<String> dictionary, int maxAttempts, long seed) {
        if (dictionary.isEmpty() || dictionary == null) {
            throw new IllegalArgumentException("Словарь не должен быть пустым");
        }

        Random random = new Random(seed);
        int randomIdx = random.nextInt(dictionary.size());
        String answer = dictionary.get(randomIdx);

        return new GameSession(answer, maxAttempts);
    }

    public boolean isFinished() {
        return status != Status.IN_PROGRESS;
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

    public Status getStatus() {
        return status;
    }
}
