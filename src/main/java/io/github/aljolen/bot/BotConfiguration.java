package io.github.aljolen.bot;

import java.net.http.HttpClient;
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
    PrinterServiceClient client(BotConfigurationProperties config){
        return new PrinterServiceClient(
                HttpClient.newHttpClient(),
                config.printerServiceHost()
        );
    }

    @Bean
    PrinterBot printerBot(PrinterServiceClient client, BotConfigurationProperties config) {
        return new PrinterBot(
                client,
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
