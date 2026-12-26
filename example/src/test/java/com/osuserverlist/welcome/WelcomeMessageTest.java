package com.osuserverlist.welcome;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class WelcomeMessageTest {

    @TempDir
    Path folder;

    @Test
    void readsTheMessage() throws Exception {
        assertEquals("", WelcomeMessage.read(folder));

        Files.writeString(folder.resolve("settings.properties"), "message =   \n");
        assertEquals("", WelcomeMessage.read(folder));

        Files.writeString(folder.resolve("settings.properties"), "message = Schön, dass du da bist!\n");
        assertEquals("Schön, dass du da bist!", WelcomeMessage.read(folder));
    }
}
