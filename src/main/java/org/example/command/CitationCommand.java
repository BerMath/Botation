package org.example.command;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.awt.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CitationCommand  implements ICommand {

    @Override
    public String getName() {
        return "citation";
    }

    @Override
    public String getDescription() {
        return "Affiche une citation aléatoire inspirante";
    }

    @Override
    public void execute(MessageReceivedEvent event, String[] args) {
        if (args.length > 0) {
            event.getChannel().sendMessage("⚠️ Cette commande ne prend pas d'arguments").queue();
            return;
        }

        try {
            String[] citation = getRandomCitation();

            EmbedBuilder embed = new EmbedBuilder();
            embed.setDescription("\"" + citation[0] + "\"");
            embed.setAuthor(citation[1]);
            embed.setColor(Color.YELLOW);
            embed.setFooter("Citation du jour");

            event.getChannel().sendMessageEmbeds(embed.build()).queue();
        } catch (Exception e) {
            event.getChannel().sendMessage("Erreur: Impossible de récupérer une citation").queue();
            e.printStackTrace();
        }
    }

    private String[] getRandomCitation() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://zenquotes.io/api/random"))
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JsonObject json = JsonParser.parseString(response.body()).getAsJsonArray().get(0).getAsJsonObject();
        String content = json.get("q").getAsString();
        String author = json.get("a").getAsString();

        return new String[]{content, author};
    }
}
