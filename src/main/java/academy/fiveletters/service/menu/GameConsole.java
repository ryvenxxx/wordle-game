package academy.fiveletters.service.menu;

import academy.fiveletters.dictionary.GameDictionary;
import academy.fiveletters.model.GameSession;
import academy.fiveletters.model.GameStatus;
import academy.fiveletters.model.GuessResult;
import academy.fiveletters.service.GameService;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;

public class GameConsole {
    private static final String CHOICE_PROMPT = "Выберите пункт: ";

    private ArgsParser arguments;
    private GameService service;
    private GameDictionary dictionary;

    public GameConsole(GameDictionary dictionary, ArgsParser argsParser) {
        this.dictionary = dictionary;
        arguments = argsParser;
        service = new GameService();
    }

    public int run() {
        Scanner sc = new Scanner(System.in, StandardCharsets.UTF_8);
        return arguments.isCheck() ? runCheck(sc) : runNormal(sc);
    }

    private int runCheck(Scanner sc) {
        GameSession session;

        if (arguments.seedMode()) {
            session = service.startGame(dictionary, GameSession.DEFAULT_MAX_ATTEMPTS, arguments.requireSeed());
            gameCore(sc, session);
        } else if (arguments.answerIsPresent() && arguments.guessIsPresent()) {
            session = new GameSession(arguments.requireAnswer(), GameSession.DEFAULT_MAX_ATTEMPTS);
            try {
                var guessResult = service.applyGuess(session, arguments.requireGuess());
                printAttemptResult(guessResult);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        } else if (arguments.answerIsPresent()) {
            session = new GameSession(arguments.requireAnswer(), GameSession.DEFAULT_MAX_ATTEMPTS);
            gameCore(sc, session);
        }
        System.out.println();
        showMenu(sc);
        return 0;
    }

    private int runNormal(Scanner sc) {
        System.out.println("Добро пожаловать в игру «5 БУКВ»! Угадай слово из " + GameDictionary.WORD_LENGTH
                + " букв за " + GameSession.DEFAULT_MAX_ATTEMPTS + " попыток.");
        System.out.println();
        showMenu(sc);
        return 0;
    }

    public void showMenu(Scanner sc) {
        while (true) {
            System.out.println("1. Новая игра");
            System.out.println("2. Выход");
            System.out.print(CHOICE_PROMPT);
            if (!sc.hasNextLine()) {
                return;
            }
            String command = sc.nextLine();
            System.out.println();

            switch (command) {
                case "1" -> {
                    playGame(sc);
                    System.out.println();
                }
                case "2" -> {
                    System.out.println("До встречи!");
                    return;
                }
                default -> System.out.println("Неизвестный пункт меню: " + command);
            }
        }
    }

    public void playGame(Scanner sc) {
        long seed = new Random().nextLong();
        GameSession session = service.startGame(new GameDictionary(), GameSession.DEFAULT_MAX_ATTEMPTS, seed);

        System.out.println("Слово загадано! Можешь попытаться угадать, написав своё слово \uD83D\uDC47");
        gameCore(sc, session);
        System.out.println("\nSeed игры: " + seed + "\n");
    }

    public void gameCore(Scanner sc, GameSession session) {
        while (session.getStatus() == GameStatus.IN_PROGRESS) {
            System.out.println("Если хотите выйти нажмите 'q'");
            System.out.print("Попытка: " + (session.getAttemptsUsed() + 1) + "\n");

            if (!sc.hasNextLine()) {
                return;
            }
            String guess = sc.nextLine();
            if (guess.strip().equalsIgnoreCase("q")) {
                return;
            }
            System.out.println();

            try {
                var guessResult = service.applyGuess(session, guess);
                printAttemptResult(guessResult);
                System.out.println(service.getStatusMessage(session));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void printAttemptResult(GuessResult guessResult) {
        System.out.println(guessResult.getMarkString() + " " + guessResult.guess());
    }
}
