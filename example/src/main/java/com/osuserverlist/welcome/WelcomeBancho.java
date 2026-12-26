package com.osuserverlist.welcome;

import org.pf4j.Extension;

import com.osuserverlist.bjar.plugin.api.BanchoExtension;
import com.osuserverlist.bjar.plugin.api.BanchoPluginRegistry;

/** osu!(stable): a notification in the game after every login. */
@Extension
public class WelcomeBancho implements BanchoExtension {

    @Override
    public void register(BanchoPluginRegistry registry) {
        registry.onLogin(login -> {
            String message = WelcomeMessage.read(registry.context().dataDir());
            if (!message.isEmpty()) {
                login.player().notify(message);
            }
        });
    }
}
