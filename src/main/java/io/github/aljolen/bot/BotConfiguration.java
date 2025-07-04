package io.github.aljolen.bot;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Configuration
@EnableConfigurationProperties(BotConfigurationProperties.class)
public class BotConfiguration{

    @Bean
    PrinterBot printerBot(BotConfigurationProperties config) {
        return new PrinterBot(
                config.token(),
                config.username(),
                config.creator()
        );
    }

    @Bean
    TelegramBotsApi api(PrinterBot bot) throws TelegramApiException {
        TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
        api.registerBot(bot);
        return api;
    }
}
