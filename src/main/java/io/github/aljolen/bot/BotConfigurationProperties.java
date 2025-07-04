package io.github.aljolen.bot;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("bot")
public record BotConfigurationProperties(
        String printerServiceHost,
        String username,
        String token,
        long creator
) {
}
