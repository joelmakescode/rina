package de.jmc.rina;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockbukkit.mockbukkit.matcher.plugin.PluginManagerFiredEventFilterMatcher.hasFiredFilteredEvent;

import java.util.Objects;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.event.player.PlayerJoinEvent;
import org.hamcrest.MatcherAssert;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;
import org.mockbukkit.mockbukkit.ServerMock;
import org.mockbukkit.mockbukkit.entity.PlayerMock;

class RinaTest {
    private ServerMock server;

    @BeforeEach
    void setup() {
        server = MockBukkit.mock();
        MockBukkit.load(Rina.class);
    }

    @AfterEach
    void tearDown() {
        MockBukkit.unmock();
    }

    @Test
    void playerGetsWelcomeMessageOnJoin() {
        PlayerMock playerMock = server.addPlayer("Test");
        String message = PlainTextComponentSerializer.plainText()
                .serialize(Objects.requireNonNull(playerMock.nextComponentMessage()));
        assertThat(message).isEqualTo("Welcome on this Server, Test!");
    }

    @Test
    void joinMessageIsHidden() {
        server.addPlayer("Test");
        MatcherAssert.assertThat(
                server.getPluginManager(),
                hasFiredFilteredEvent(PlayerJoinEvent.class, event -> event.joinMessage() == null));
    }
}
