package com.osuserverlist.welcome;

import org.pf4j.Extension;

import com.osuserverlist.koneko.plugin.api.KonekoExtension;
import com.osuserverlist.koneko.plugin.api.PluginRegistry;
import com.osuserverlist.koneko.plugin.api.PluginSlot;
import com.osuserverlist.koneko.plugin.api.Slots;

/** The website: a banner at the top of every page. */
@Extension
public class WelcomeKoneko implements KonekoExtension {

    @Override
    public void register(PluginRegistry registry) {
        registry.components("/vue")
                .state("message", ctx -> WelcomeMessage.read(registry.context().dataDir()))
                .slot(PluginSlot.of(Slots.PAGE_TOP, "welcome-banner"));
    }
}
