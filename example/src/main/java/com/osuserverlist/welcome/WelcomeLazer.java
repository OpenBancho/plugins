package com.osuserverlist.welcome;

import java.util.Map;

import org.pf4j.Extension;

import com.osuserverlist.lazer.plugin.api.LazerExtension;
import com.osuserverlist.lazer.plugin.api.LazerPluginRegistry;

/** osu!(lazer): the message for clients and tools that ask for it. */
@Extension
public class WelcomeLazer implements LazerExtension {

    @Override
    public void register(LazerPluginRegistry registry) {
        registry.route("GET", "/api/v2/welcome",
                ctx -> ctx.json(Map.of("message", WelcomeMessage.read(registry.context().dataDir()))));
    }
}
