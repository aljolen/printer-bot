package io.github.aljolen.bot;

import static org.telegram.abilitybots.api.objects.Locality.USER;
import static org.telegram.abilitybots.api.objects.Privacy.PUBLIC;
import static org.telegram.abilitybots.api.util.AbilityUtils.getChatId;

import java.io.IOException;
import java.io.InputStream;
import org.telegram.abilitybots.api.bot.AbilityBot;
import org.telegram.abilitybots.api.objects.Ability;
import org.telegram.abilitybots.api.objects.Reply;
import org.telegram.abilitybots.api.toggle.BareboneToggle;
import org.telegram.telegrambots.meta.api.methods.GetFile;
import org.telegram.telegrambots.meta.api.objects.Document;
import org.telegram.telegrambots.meta.api.objects.File;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class PrinterBot extends AbilityBot {

    private final long creator;
    private final PrinterServiceClient client;

    public PrinterBot(
            PrinterServiceClient client,
            String botToken, String botUsername, long creator) {
        super(botToken, botUsername, new BareboneToggle());
        this.client = client;
        this.creator = creator;
    }

    /** Defines the actions of the bot to perform as a response to a certain type of commands
     */
    public Ability greet() {
        return Ability
                .builder()
                .name("start")      // the name of the command
                .locality(USER)     // Type of chats, where this command applies (USER, GROUP etc.)
                .privacy(PUBLIC)    // who can invoke this command (PUBLIC=anybody, ADMIN=only admin)
                .action(ctx -> greet(ctx.update()))    // action to perform on the invocation of the command
                .build();
    }

    private void greet(Update upd) {
        silent.send("Hi!", getChatId(upd));
    }

    public Reply replyOnDocument(){
        return Reply.of(
                (bot, upd) -> printDocument(upd),
                upd -> upd.hasMessage() && upd.getMessage().hasDocument()
        );
    }

    private void printDocument(Update upd) {
        InputStream stream = getDocumentInputStream(upd);
        client.createJob(stream);
        try {
            stream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private InputStream getDocumentInputStream(Update upd) {
        Document document = upd.getMessage().getDocument();
        GetFile getFileRequest = GetFile
                .builder()
                .fileId(document.getFileId())
                .build();

        try {
            File filePath = execute(getFileRequest);
            return downloadFileAsStream(filePath);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public long creatorId() {
        return creator;
    }
}
