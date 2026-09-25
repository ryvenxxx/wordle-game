package academy.fiveletters.model;

import java.util.List;

public record GuessResult(String guess, List<LetterMark> markList, GameStatus gameStatus) {
    public String getMarkString() {
        StringBuilder sb = new StringBuilder();
        for (LetterMark letterMark : markList) {
            sb.append(letterMark.toString());
        }
        return sb.toString();
    }
}
