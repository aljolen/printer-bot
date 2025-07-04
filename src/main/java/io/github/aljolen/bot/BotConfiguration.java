package io.github.aljolen.bot;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(BotConfigurationProperties.class)
public class BotConfiguration {

    @Bean
    PrinterBot printerBot(
            BotConfigurationProperties config
    ) {
        return new PrinterBot(
                config.token(),
                config.username(),
                config.creator()
        );
    }
}
