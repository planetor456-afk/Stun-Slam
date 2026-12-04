package dev.planetor.stunslam;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ThreadLocalRandom;

public final class StunSlamClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("Stun-Slam");

    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("stun_slam", "controls")
    );

    private static final KeyMapping RUN_TEST = KeyBindingHelper.registerKeyBinding(
            new KeyMapping(
                    "key.stun_slam.run_test",
                    InputConstants.Type.KEYSYM,
                    InputConstants.KEY_G,
                    CATEGORY
            )
    );

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (RUN_TEST.consumeClick()) {
                if (client.player == null) {
                    LOGGER.info("Stun Slam test requested outside a world; nothing to simulate.");
                    continue;
                }

                boolean passed = runSimulation();
                String result = passed
                        ? "Stun Slam test: simulated sequence passed."
                        : "Stun Slam test: simulated sequence failed (test failure roll).";

                client.player.displayClientMessage(Component.literal(result), false);
                LOGGER.info(result);
            }
        });

        LOGGER.info("Stun Slam test harness initialized. Press G to run the local simulation.");
    }

    /**
     * Runs a harmless local simulation only. It does not inspect or alter the
     * player's inventory, change the selected slot, send clicks, or interact
     * with entities or the server.
     */
    private static boolean runSimulation() {
        LOGGER.info("[TEST] Step 1: simulated axe stage.");
        LOGGER.info("[TEST] Step 2: simulated mace stage.");

        // A 40% simulated failure rate for repeatable test scenarios.
        boolean failed = ThreadLocalRandom.current().nextDouble() < 0.40;
        LOGGER.info("[TEST] Result: {}", failed ? "FAIL" : "PASS");
        return !failed;
    }
}
