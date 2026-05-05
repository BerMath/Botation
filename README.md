# 🤖 Discord Bot - Java Edition

Un bot Discord complet et extensible écrit en Java avec JDA (Java Discord API).

## 📋 Table des matières

- [Fonctionnalités](#-fonctionnalités)
- [Installation](#-installation)
- [Configuration](#-configuration)
- [Commandes](#-commandes)
- [Architecture](#-architecture)
- [Ajouter une nouvelle commande](#-ajouter-une-nouvelle-commande)
- [Dépendances](#-dépendances)

---

## ✨ Fonctionnalités

✅ **Système de commandes modulaire** - Pattern Command pour ajouter des commandes facilement  
✅ **Gestion d'erreurs robuste** - Messages d'erreur clairs et embeds Discord  
✅ **Logging avec timestamp** - Suivi de toutes les commandes en console  
✅ **Intégration d'APIs externes** - Récupération de citations et blagues depuis des APIs  
✅ **Sondages interactifs** - Créer des sondages avec réactions emoji  
✅ **Variables d'environnement** - Token Discord sécurisé dans `.env`

---

## 🚀 Installation

### Prérequis

- **Java 11+** (testé avec OpenJDK 25)
- **Maven 3.6+**
- **Un serveur Discord** où tu as les droits d'ajouter un bot

### Étapes

1. **Clone ou télécharge le projet**
```bash
git clone <votre-repo>
cd Discord-bot
```

2. **Installe les dépendances**
```bash
mvn clean install
```

3. **Crée un bot sur Discord Developer Portal**
    - Va sur https://discord.com/developers/applications
    - Clique sur "New Application"
    - Onglet "Bot" → "Add Bot"
    - Copie le **TOKEN**

4. **Active les Privileged Gateway Intents**
    - Dans l'onglet "Bot"
    - Active **MESSAGE CONTENT INTENT**

5. **Configure le `.env`**
```bash
# À la racine du projet
DISCORD_TOKEN=ton_token_ici
```

6. **Invite le bot sur ton serveur**
    - Onglet "OAuth2" → "URL Generator"
    - Scopes: `bot`
    - Permissions: `Send Messages`, `Read Messages`, `Add Reactions`
    - Copie l'URL générée et ouvre-la

7. **Lance le bot**
```bash
mvn exec:java -Dexec.mainClass="org.example.Main"
```

Ou depuis ton IDE : clique sur le bouton **Run** 🚀

---

## ⚙️ Configuration

### Variables d'environnement (`.env`)

```env
DISCORD_TOKEN=ton_token_discord_ici
```

### Préfixe des commandes

Le préfixe par défaut est `!`

Pour le changer, modifie dans `CommandManager.java` :
```java
private String prefix = "!";  // Remplace par ce que tu veux
```

---

## 💬 Commandes

### `!ping`
Affiche la latence du bot en millisecondes.

**Usage:** `!ping`

**Réponse:** `Pong! 45ms`

---

### `!help`
Liste toutes les commandes disponibles avec leurs descriptions en un bel embed.

**Usage:** `!help`

**Réponse:** Embed coloré avec toutes les commandes

---

### `!joke`
Récupère une blague aléatoire depuis l'API officielle.

**Usage:** `!joke`

**Réponse:**
```
😂 Why don't scientists trust atoms?

Because they make up everything!
```

---

### `!citation`
Affiche une citation inspirante aléatoire.

**Usage:** `!citation`

**Réponse:** Citation avec auteur en embed jaune

---

### `!poll`
Crée un sondage interactif avec réactions emoji.

**Usage:** `!poll question | option1 | option2 | option3`

**Exemple:**
```
!poll Quel langage préfères-tu? | Java | Python | Rust
```

**Réponse:** Message avec les options et réactions 1️⃣ 2️⃣ 3️⃣

**Limites:**
- Minimum: 2 options (question + 1 option)
- Maximum: 5 options

---

## 🏗️ Architecture

### Structure du projet

```
src/main/java/org/example/
├── Main.java                 # Point d'entrée
├── command/
│   ├── ICommand.java         # Interface des commandes
│   ├── CommandManager.java   # Gestionnaire de commandes
│   ├── PingCommand.java
│   ├── HelpCommand.java
│   ├── JokeCommand.java
│   ├── CitationCommand.java
│   └── PollCommand.java
└── utils/
    └── Logger.java           # Logging avec timestamp
```

### Flux d'exécution

```
Message reçu
    ↓
CommandManager vérifie le prefix
    ↓
Parse le nom de commande et arguments
    ↓
Cherche la commande dans la Map
    ↓
Exécute la commande ou affiche une erreur
    ↓
Log la commande en console
```

### Pattern Command

Chaque commande implémente `ICommand` :

```java
public interface ICommand {
    String getName();                                    // Nom de la commande
    String getDescription();                             // Description
    void execute(MessageReceivedEvent event, String[] args);  // Exécution
}
```

---

## ➕ Ajouter une nouvelle commande

### Étape 1 : Créer la classe

```java
package org.example.command;

import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

public class MaCommande implements ICommand {
    
    @Override
    public String getName() {
        return "macommande";  // Nom de la commande
    }
    
    @Override
    public String getDescription() {
        return "Description de ma commande";
    }
    
    @Override
    public void execute(MessageReceivedEvent event, String[] args) {
        // Ton code ici
        event.getChannel().sendMessage("Coucou!").queue();
    }
}
```

### Étape 2 : L'enregistrer dans Main

```java
// Dans Main.java
MaCommande maCommande = new MaCommande();
commandManager.registerCommand(maCommande);
commands.put(maCommande.getName(), maCommande);
```

### Étape 3 : Tester

```
!macommande
```

Voilà ! 🎉

---

## 📦 Dépendances

### Maven (pom.xml)

```xml
<!-- JDA - Java Discord API -->
<dependency>
    <groupId>net.dv8tion</groupId>
    <artifactId>JDA</artifactId>
    <version>6.4.1</version>
</dependency>

<!-- Dotenv - Variables d'environnement -->
<dependency>
    <groupId>io.github.cdimascio</groupId>
    <artifactId>dotenv-java</artifactId>
    <version>3.2.0</version>
</dependency>

<!-- GSON - Parsing JSON -->
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

---

## 🐛 Dépannage

### "Token may not be null"
- Vérifie que le fichier `.env` existe à la racine du projet
- Vérifie que la variable s'appelle bien `DISCORD_TOKEN`

### "ConnectException" sur les APIs
- Vérifie ta connexion internet
- L'API peut être temporairement indisponible
- Essaie `!help` pour vérifier que le bot répond

### Le bot n'a pas les permissions
- Va sur ton serveur Discord
- Fais un clic droit sur le bot → "Permissions"
- Active "Envoyer des messages", "Ajouter des réactions", etc.

### MESSAGE_CONTENT_INTENT error
- Va sur Discord Developer Portal
- Bot → Privileged Gateway Intents
- Active **MESSAGE CONTENT INTENT**
- Attends 30 secondes et redémarre le bot

---

## 📝 Logs

Les commandes sont loggées avec timestamp :

```
[2026-05-05 11:45:30] 📨 Mathieu -> !ping 
[2026-05-05 11:45:35] 📨 Mathieu -> !citation 
[2026-05-05 11:45:40] ❌ Commande inconnue: polo
[2026-05-05 11:45:45] 📨 Mathieu -> !joke 
```

---

## 🤝 Contribution

Pour ajouter une feature :
1. Crée une nouvelle classe de commande
2. Enregistre-la dans `Main.java`
3. Teste avec `!macommande`

---

## 📄 Licence

Ce projet est open source et libre d'utilisation.

---

## 💡 Améliorations futures possibles

- [ ] Commande `!userinfo` - Infos sur l'utilisateur
- [ ] Commande `!dice` - Lancer des dés
- [ ] Stockage en base de données (statistiques)
- [ ] Système de points/XP
- [ ] Modération (kick, ban, mute)
- [ ] Musique (Lavalink)
- [ ] Dashboard web

---

## 👤 Auteur

Fait avec ❤️ en Java

---

**Besoin d'aide ?** Vérifie la section [Dépannage](#-dépannage) ou relance le bot ! 🚀