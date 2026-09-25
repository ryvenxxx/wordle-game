package academy.fiveletters.service;

import academy.fiveletters.dictionary.GameDictionary;
import academy.fiveletters.model.GameSession;
import academy.fiveletters.model.GameStatus;
import academy.fiveletters.model.GuessResult;
import academy.fiveletters.model.LetterMark;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameService {
    private GameDictionary dictionary;

    public GameService() {
        this.dictionary = new GameDictionary();
    }

    public GameSession startGame(GameDictionary dictionary, int maxAttempts, long seed) {
        this.dictionary = dictionary;

        Random random = new Random(seed);
        int randomIdx = random.nextInt(dictionary.size());
        String answer = dictionary.get(randomIdx);

        return new GameSession(answer, maxAttempts);
    }

    public GuessResult applyGuess(GameSession session, String guess) {
        if (isFinished(session)) {
            throw new IllegalStateException("Игра закончена");
        }

        guess = guess.strip().toLowerCase();

        validateGuess(guess);

        List<LetterMark> markList = letterMarker(session.getAnswer(), guess);

        session.makeAttempt(guess, solved(markList));

        return new GuessResult(guess, markList, session.getStatus());
    }

    public String getStatusMessage(GameSession session) {
        if (session.getStatus() == GameStatus.LOSE) {
            return "Вы проиграли! Загаданное слово: " + session.getAnswer();
        } else if (session.getStatus() == GameStatus.WIN) {
            return "Победа!! Загаданное слово:" + session.getAnswer();
        }
        return "Игра в процессе.";
    }

    public List<LetterMark> letterMarker(String answer, String guess) {
        List<LetterMark> marks = new ArrayList<>();
        List<Boolean> used = new ArrayList<>();

        for (int i = 0; i < answer.length(); i++) {
            if (answer.charAt(i) == guess.charAt(i)) {
                marks.add(LetterMark.CORRECT);
                used.add(true);
            } else {
                marks.add(LetterMark.WRONG);
                used.add(false);
            }
        }

        for (int i = 0; i < guess.length(); i++) {
            if (marks.get(i) == LetterMark.CORRECT) {
                continue;
            }
            for (int j = 0; j < answer.length(); j++) {
                if (guess.charAt(i) == answer.charAt(j) && !used.get(j)) {
                    marks.set(i, LetterMark.PARTIAL);
                    used.set(j, true);
                    break;
                }
            }
        }
        return marks;
    }

    public void validateGuess(String guess) {
        if (guess.length() != GameDictionary.WORD_LENGTH) {
            throw new IllegalArgumentException(
                    "Слово должно состоять ровно из " + GameDictionary.WORD_LENGTH + " букв");
        }

        if (nonLetters(guess)) {
            throw new IllegalArgumentException("Слово должно содержать только буквы");
        }

        if (!dictionary.getList().contains(guess)) {
            throw new IllegalArgumentException("Такого слова нет в словаре");
        }
    }

    private boolean nonLetters(String guess) {
        for (int i = 0; i < guess.length(); i++) {
            if (!Character.isLetter(guess.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    private boolean solved(List<LetterMark> markList) {
        return markList.stream().allMatch(LetterMark.CORRECT::equals);
    }

    private boolean isFinished(GameSession session) {
        return session.getStatus() != GameStatus.IN_PROGRESS;
    }
}
