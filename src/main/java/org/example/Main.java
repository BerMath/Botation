package org.example;

import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;
import org.example.command.*;

import javax.security.auth.login.LoginException;
import java.util.HashMap;
import java.util.Map;

public class Main {
    static void main(String[] args) throws LoginException {
        Dotenv dotenv = Dotenv.load();
        String token = dotenv.get("TOKEN_DISCORD");

        CommandManager commandManager = new CommandManager();
        Map<String, ICommand> commands = new HashMap<>();

        // Enregistrer les commandes
        PingCommand ping = new PingCommand();
        JokeCommand joke = new JokeCommand();
        PollCommand poll = new PollCommand();
        HelpCommand help = new HelpCommand(commands);

        commandManager.registerCommand(ping);
        commandManager.registerCommand(joke);
        commandManager.registerCommand(poll);
        commandManager.registerCommand(help);

        commands.put(ping.getName(), ping);
        commands.put(joke.getName(), joke);
        commands.put(poll.getName(), poll);
        commands.put(help.getName(), help);

        CitationCommand citation = new CitationCommand();
        commandManager.registerCommand(citation);
        commands.put(citation.getName(), citation);

        JDA jda = JDABuilder.createDefault(token)
                .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                .addEventListeners(commandManager)
                .build();
    }

}