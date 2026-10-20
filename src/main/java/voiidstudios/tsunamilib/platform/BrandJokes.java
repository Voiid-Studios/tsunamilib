package voiidstudios.tsunamilib.platform;

import voiidstudios.tsunamilib.log.YALogger;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public final class BrandJokes {
    private interface Line {
        void send(YALogger logger);
    }

    private static final class Joke {
        private final int chance;
        private final Line[] lines;

        private Joke(int chance, Line[] lines) {
            this.chance = chance;
            this.lines = lines;
        }
    }

    private static final Map<String, Joke> JOKES = new HashMap<>();

    static {
        register("Paper", 15,
                passiveInfo("Oh, so you use Paper...? Here comes the Tsunami! <3"),
                passiveInfo("..."),
                passiveInfo("SPLASH!"),
                passiveQuestion("Paper feels wet... doesn't it?"));

        register("Leaf", 15,
                passiveInfo("Running on Leaf...? Perfect timing for a Tsunami! <3"),
                passiveInfo("..."),
                passiveInfo("SPLASH!"),
                passiveQuestion("Well, now your Leaf is well hydrated... maybe a little TOO hydrated?"));
    }

    private BrandJokes() {}

    private static void register(String brand, int chance, Line... lines) {
        JOKES.put(brand.toLowerCase(Locale.ROOT), new Joke(Math.max(0, Math.min(100, chance)), lines));
    }

    public static void play(String brand, boolean guaranteed, YALogger logger) {
        if (brand == null) {
            return;
        }

        Joke joke = JOKES.get(brand.toLowerCase(Locale.ROOT));
        if (joke == null) {
            return;
        }

        if (!guaranteed && ThreadLocalRandom.current().nextInt(100) >= joke.chance) {
            return;
        }

        for (Line line : joke.lines) {
            line.send(logger);
        }
    }

    private static Line info(String message) { return logger -> logger.info(message); }
    private static Line process(String message) { return logger -> logger.process(message); }
    private static Line success(String message) { return logger -> logger.success(message); }
    private static Line failure(String message) { return logger -> logger.failure(message); }
    private static Line warning(String message) { return logger -> logger.warning(message); }
    private static Line severe(String message) { return logger -> logger.severe(message); }
    private static Line passiveInfo(String message) { return logger -> logger.passiveInfo(message); }
    private static Line passiveQuestion(String message) { return logger -> logger.passiveQuestion(message); }
    private static Line passiveWarning(String message) { return logger -> logger.passiveWarning(message); }
    private static Line passiveSevere(String message) { return logger -> logger.passiveSevere(message); }
}