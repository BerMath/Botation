package org.example.command;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

import java.awt.*;
import java.util.Map;

public class HelpCommand implements ICommand {
    private Map<String, ICommand> commands;

    public HelpCommand(Map<String, ICommand> commands) {
        this.commands = commands;
    }

    @Override
    public String getName() {
        return "help";
    }

    @Override
    public String getDescription() {
        return "Affiche toutes les commandes disponibles";
    }

    @Override
    public void execute(MessageReceivedEvent event, String[] args) {
        EmbedBuilder embed = new EmbedBuilder();
        embed.setTitle("📚 Commandes disponibles");
        embed.setColor(Color.BLUE);

        for (ICommand cmd : commands.values()) {
            embed.addField("!" + cmd.getName(), cmd.getDescription(), false);
        }

        event.getChannel().sendMessageEmbeds(embed.build()).queue();
    }
}