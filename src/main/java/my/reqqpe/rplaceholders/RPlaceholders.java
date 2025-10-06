package my.reqqpe.rplaceholders;

import me.clip.placeholderapi.expansion.Configurable;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class RPlaceholders extends PlaceholderExpansion implements Configurable {


    private Map<String, Object> defaults = new HashMap<>();
    private final Map<String, Object> firstRunExamples = Map.of(
            "example1", "&cMy telegram t.me/reqqpeDev",
            "example2", "&fLogo"
    );

    @Override
    public @NotNull String getIdentifier() {
        return "rpl";
    }

    @Override
    public @NotNull String getAuthor() {
        return "reqqpe";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0.0";
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public boolean canRegister() {
        if (defaults.isEmpty()) {
            defaults.putAll(firstRunExamples);
        }
        return true;
    }


    @Override
    public Map<String, Object> getDefaults() {
        return defaults;
    }

    @Override
    public String onPlaceholderRequest(Player player, @NotNull String params) {

        String value = getString(params, "Ошибка");

        return Colorizer.color(value);

    }




}
