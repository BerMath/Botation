package org.example.command;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.emoji.Emoji;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

import java.awt.*;

public class PollCommand implements ICommand {

    @Override
    public String getName() {
        return "poll";
    }

    @Override
    public String getDescription() {
        return "Crée un sondage avec réactions";
    }

    @Override
    public void execute(MessageReceivedEvent event, String[] args) {
        // Vérifier les arguments
        if (args.length == 0) {
            sendUsage(event);
            return;
        }

        String fullMessage = String.join(" ", args);
        String[] parts = fullMessage.split("\\|");

        if (parts.length < 2) {
            sendUsage(event);
            return;
        }

        String question = parts[0].trim();
        String[] emojis = {"1️⃣", "2️⃣", "3️⃣", "4️⃣", "5️⃣"};

        // Vérifier qu'on n'a pas trop d'options
        if (parts.length - 1 > 5) {
            event.getChannel().sendMessage("❌ Maximum 5 options par sondage!").queue();
            return;
        }

        StringBuilder pollMessage = new StringBuilder("📊 **" + question + "**\n\n");

        for (int i = 1; i < parts.length; i++) {
            pollMessage.append(emojis[i - 1]).append(" ").append(parts[i].trim()).append("\n");
        }

        event.getChannel().sendMessage(pollMessage.toString()).queue(message -> {
            // Ajouter les réactions
            for (int i = 1; i < parts.length; i++) {
                message.addReaction(Emoji.fromUnicode(emojis[i - 1])).queue();
            }
        });
    }

    private void sendUsage(MessageReceivedEvent event) {
        EmbedBuilder embed = new EmbedBuilder();
        embed.setTitle("📊 Commande: " + getName());
        embed.setDescription(getDescription());
        embed.addField("Usage", "`!poll question | option1 | option2 | ...`", false);
        embed.addField("Exemple", "`!poll Quel langage? | Java | Python | Rust`", false);
        embed.addField("Limite", "Maximum 5 options par sondage", false);
        embed.setColor(Color.BLUE);
        embed.setFooter("Les réactions seront ajoutées automatiquement");

        event.getChannel().sendMessageEmbeds(embed.build()).queue();
    }
}