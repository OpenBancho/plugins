package com.osuserverlist.welcome;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** The text of the server owner. All three parts of the plugin use this class: that is what sharing one jar is for. */
final class WelcomeMessage {

    private WelcomeMessage() {
    }

    /**
     * Reads {@code message} from {@code settings.properties}. It is read every time, so a new text shows without a restart.
     *
     * @param dataDir the plugin's data folder, which is the same one on every server
     * @return the text, or an empty one when nothing should be shown
     */
    static String read(Path dataDir) {
        Path file = dataDir.resolve("settings.properties");
        if (!Files.exists(file)) {
            return "";
        }

        Properties settings = new Properties();
        try (Reader reader = Files.newBufferedReader(file)) {
            settings.load(reader);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return settings.getProperty("message", "").trim();
    }
}
