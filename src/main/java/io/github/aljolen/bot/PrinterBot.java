package io.github.aljolen.bot;

import static org.telegram.abilitybots.api.objects.Locality.USER;
import static org.telegram.abilitybots.api.objects.Privacy.PUBLIC;
import static org.telegram.abilitybots.api.util.AbilityUtils.getChatId;

import org.telegram.abilitybots.api.bot.AbilityBot;
import org.telegram.abilitybots.api.objects.Ability;
import org.telegram.abilitybots.api.toggle.BareboneToggle;
import org.telegram.telegrambots.meta.api.objects.Update;

public class PrinterBot extends AbilityBot {

    private final long creator;

    public PrinterBot(String botToken, String botUsername, long creator) {
        super(botToken, botUsername, new BareboneToggle());
        this.creator = creator;
    }

    /** Defines the actions of the bot to perform as a response to a certain type of commands
     */
    public Ability sayHelloWorldOnStart() {
        return Ability
                .builder()
                .name("start")      // the name of the command
                .locality(USER)     // Type of chats, where this command applies (USER, GROUP etc.)
                .privacy(PUBLIC)    // who can invoke this command (PUBLIC=anybody, ADMIN=only admin)
                .action(ctx -> sendHelloWorld(ctx.update()))    // action to perform on the invocation of the command
                .build();
    }

    private void sendHelloWorld(Update upd) {
        silent.send("Hello world!", getChatId(upd));
    }


    @Override
    public long creatorId() {
        return creator;
    }
}
