package org.example.command;

import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class JokeCommand implements ICommand {

    @Override
    public String getName() {
        return "joke";
    }

    @Override
    public String getDescription() {
        return "Envoie une blague aléatoire";
    }

    @Override
    public void execute(MessageReceivedEvent event, String[] args) {
        try {
            String joke = getRandomJoke();
            event.getChannel().sendMessage(joke).queue();
        } catch (Exception e) {
            event.getChannel().sendMessage("❌ Erreur: impossible de récupérer une blague").queue();
            e.printStackTrace();
        }
    }

    private String getRandomJoke() throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://official-joke-api.appspot.com/random_joke"))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
        String setup = json.get("setup").getAsString();
        String punchline = json.get("punchline").getAsString();

        return "😂 " + setup + "\n\n" + punchline;
    }
}