package de.jmc.rina.feature.welcome;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.junit.jupiter.api.Test;

class WelcomeServiceTest {
    @Test
    void insertPlayerName() {
        WelcomeService welcomeService = new WelcomeService("<green>Hello <player>");
        String text = PlainTextComponentSerializer.plainText().serialize(welcomeService.messageFor("Test"));

        assertThat(text).isEqualTo("Hello Test");
    }

    @Test
    void doesNotParseTagsInPlayerName() {
        WelcomeService welcomeService = new WelcomeService("Hello <player>");
        String text = PlainTextComponentSerializer.plainText().serialize(welcomeService.messageFor("<red> Steve"));

        assertThat(text).isEqualTo("Hello <red> Steve");
    }
}
