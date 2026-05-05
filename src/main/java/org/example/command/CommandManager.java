package org.example.command;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.example.util.Logger;

import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class CommandManager extends ListenerAdapter {
    private Map<String, ICommand> commands = new HashMap<>();
    private String prefix = "!";

    public void registerCommand(ICommand command) {
        commands.put(command.getName().toLowerCase(), command);
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        //  Ignorer les bots
        if (event.getAuthor().isBot()) return;

        String message = event.getMessage().getContentRaw();

        // Vérifier le prefix
        if (!message.startsWith(prefix)) return;

        // Parser le message
        String[] parts = message.substring(prefix.length()).split(" ");
        String commandName = parts[0].toLowerCase();
        String[] args = new String[parts.length - 1];
        System.arraycopy(parts, 1, args, 0, parts.length - 1);

        //  Logger la commande
        String argsStr = String.join(" ", args);
        Logger.command(event.getAuthor().getName(), commandName, argsStr);

        // Récupérer et exécuter la commande
        ICommand command = commands.get(commandName);

        if (command != null) {
            try {
                command.execute(event, args);
            } catch (Exception e) {
                Logger.error("Erreur lors de l'exécution de !" + commandName);
                e.printStackTrace();
                event.getChannel().sendMessage(" Erreur lors de l'exécution de la commande").queue();
            }
        } else {
            //  Commande inconnue
            Logger.error("Commande inconnue: " + commandName);
            sendUnknownCommandError(event, commandName);
        }
    }

    private void sendUnknownCommandError(MessageReceivedEvent event, String commandName) {
        EmbedBuilder embed = new EmbedBuilder();
        embed.setTitle(" Commande inconnue");
        embed.setDescription("La commande `!" + commandName + "` n'existe pas.");
        embed.addField("Commandes disponibles", "Tape `!help` pour voir toutes les commandes", false);
        embed.setColor(Color.RED);

        event.getChannel().sendMessageEmbeds(embed.build()).queue();
    }
}