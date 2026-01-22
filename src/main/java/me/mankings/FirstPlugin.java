package me.mankings;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

public class FirstPlugin extends JavaPlugin {

    public FirstPlugin(@NonNullDecl JavaPluginInit init) { super(init); }

    @Override
    protected void setup() {
        super.setup();
        this.getCommandRegistry().registerCommand(new FirstCommand("hello", "My first command!", false));
    }
}


