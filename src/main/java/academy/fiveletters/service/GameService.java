package academy.fiveletters.service;

import academy.fiveletters.dictionary.GameDictionary;
import academy.fiveletters.model.GameSession;

import java.util.Random;

public class GameService {

    public GameSession startGame(GameDictionary dictionary, int maxAttempts, long seed) {

        Random random = new Random(seed);
        int randomIdx = random.nextInt(dictionary.size());
        String answer = dictionary.get(randomIdx);

        return new GameSession(answer, maxAttempts);
    }

//    public boolean isFinished() {
//        return session.getStatus() != GameStatus.IN_PROGRESS;
//    }
}
