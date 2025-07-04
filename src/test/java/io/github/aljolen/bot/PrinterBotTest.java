package io.github.aljolen.bot;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PrinterBotTest {

    @Test
    void creatorId() {
        PrinterBot bot = new PrinterBot(null, "token", "brotherbot", 1337);


        assertEquals(bot.creatorId(), 1337);
        assertEquals(bot.getBotUsername(), "brotherbot");
        assertEquals(bot.getBotToken(), "token");

    }
}