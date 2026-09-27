package academy.fiveletters;

import academy.fiveletters.dictionary.GameDictionary;
import academy.fiveletters.service.menu.ArgsParser;
import academy.fiveletters.service.menu.GameConsole;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Точка входа в игру «5 букв». */
public final class Main {

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    private Main() {}

    public static void main(String[] args) {
        LOG.debug("Аргументы запуска: {}", String.join(" ", args));

        int exitCode = new GameConsole(new GameDictionary(), ArgsParser.parse(args)).run();
        System.exit(exitCode);
    }
}
