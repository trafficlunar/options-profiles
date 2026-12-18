package net.trafficlunar.optionsprofiles.profiles.loaders;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import me.flashyreese.mods.sodiumextra.client.SodiumExtraClientMod;
import me.flashyreese.mods.sodiumextra.client.config.SodiumExtraGameOptions;
import me.flashyreese.mods.sodiumextra.common.util.IdentifierSerializer;
import net.minecraft.resources.Identifier;
import com.google.gson.FieldNamingPolicy;
import net.trafficlunar.optionsprofiles.OptionsProfilesMod;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;

public class SodiumExtraLoader {
    public static void load(Path file) {
        try (FileReader reader = new FileReader(file.toFile())) {
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(Identifier.class, new IdentifierSerializer())
                    .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                    .create();
            SodiumExtraGameOptions configuration = gson.fromJson(reader, SodiumExtraGameOptions.class);

            apply(configuration);
        } catch (IOException e) {
            OptionsProfilesMod.LOGGER.error("An error occurred when loading Sodium Extra's configuration", e);
        }
    }

    private static void apply(SodiumExtraGameOptions configuration) {
        SodiumExtraGameOptions options = SodiumExtraClientMod.options();
        options.animationSettings = configuration.animationSettings;
        options.particleSettings = configuration.particleSettings;
        options.detailSettings = configuration.detailSettings;
        options.renderSettings = configuration.renderSettings;
        options.extraSettings = configuration.extraSettings;
        options.writeChanges();
    }
}