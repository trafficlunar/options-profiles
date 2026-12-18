package net.trafficlunar.optionsprofiles.profiles.loaders;

import net.caffeinemc.mods.sodium.client.render.chunk.DeferMode;
import net.caffeinemc.mods.sodium.client.render.chunk.translucent_sorting.QuadSplittingMode;
import net.trafficlunar.optionsprofiles.OptionsProfilesMod;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.caffeinemc.mods.sodium.client.SodiumClientMod;
import net.caffeinemc.mods.sodium.client.gui.SodiumOptions;
import com.mojang.blaze3d.textures.FilterMode;

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;

public class SodiumLoader {
    public static void load(Path file) {
        try (FileReader reader = new FileReader(file.toFile())) {
            Gson gson = new GsonBuilder().create();
            Configuration configuration = gson.fromJson(reader, Configuration.class);

            apply(configuration);
        } catch (IOException e) {
            OptionsProfilesMod.LOGGER.error("An error occurred when loading Sodium's configuration", e);
        }
    }

    private static void apply(Configuration configuration) {
        if (configuration.quality.hidden_fluid_culling != null) {
            SodiumClientMod.options().quality.hiddenFluidCulling = configuration.quality.hidden_fluid_culling;
        }
        if (configuration.quality.improved_fluid_shaping != null) {
            SodiumClientMod.options().quality.improvedFluidShaping = configuration.quality.improved_fluid_shaping;
        }
        if (configuration.quality.use_closest_point_entity_sort != null) {
            SodiumClientMod.options().quality.useClosestPointEntitySort = configuration.quality.use_closest_point_entity_sort;
        }
        if (configuration.quality.pixel_filtering_mode != null) {
            SodiumClientMod.options().quality.pixelFilteringMode = configuration.quality.pixel_filtering_mode;
        }

        SodiumClientMod.options().advanced.enableMemoryTracing = configuration.advanced.enable_memory_tracing;
        SodiumClientMod.options().advanced.useAdvancedStagingBuffers = configuration.advanced.use_advanced_staging_buffers;
        SodiumClientMod.options().advanced.cpuRenderAheadLimit = configuration.advanced.cpu_render_ahead_limit;

        SodiumClientMod.options().performance.chunkBuilderThreads = configuration.performance.chunk_builder_threads;
        SodiumClientMod.options().performance.chunkBuildDeferMode = configuration.performance.chunk_build_defer_mode;
        SodiumClientMod.options().performance.animateOnlyVisibleTextures = configuration.performance.animate_only_visible_textures;
        SodiumClientMod.options().performance.useEntityCulling = configuration.performance.use_entity_culling;
        SodiumClientMod.options().performance.useFogOcclusion = configuration.performance.use_fog_occlusion;
        SodiumClientMod.options().performance.useBlockFaceCulling = configuration.performance.use_block_face_culling;
        SodiumClientMod.options().performance.useNoErrorGLContext = configuration.performance.use_no_error_g_l_context;
        SodiumClientMod.options().performance.quadSplittingMode = configuration.performance.quad_splitting_mode;

        SodiumClientMod.options().notifications.hasClearedDonationButton = configuration.notifications.has_cleared_donation_button;
        SodiumClientMod.options().notifications.hasSeenDonationPrompt = configuration.notifications.has_seen_donation_prompt;

        SodiumClientMod.options().debug.terrainSortingEnabled = configuration.debug.terrain_sorting_enabled;

        try {
            SodiumOptions.writeToDisk(SodiumClientMod.options());
        } catch (IOException e) {
            OptionsProfilesMod.LOGGER.error("An error occurred when loading Sodium's configuration", e);
        }
    }

    public static class Configuration {
        public Quality quality;
        public Advanced advanced;
        public Performance performance;
        public Notifications notifications;
        public Debug debug;

        public static class Quality {
            public Boolean hidden_fluid_culling;
            public Boolean improved_fluid_shaping;
            public Boolean use_closest_point_entity_sort;
            public FilterMode pixel_filtering_mode;
        }

        public static class Advanced {
            public boolean enable_memory_tracing;
            public boolean use_advanced_staging_buffers;
            public int cpu_render_ahead_limit;
        }

        public static class Performance {
            public int chunk_builder_threads;
            public DeferMode chunk_build_defer_mode;
            public boolean animate_only_visible_textures;
            public boolean use_entity_culling;
            public boolean use_fog_occlusion;
            public boolean use_block_face_culling;
            public boolean use_no_error_g_l_context;
            public QuadSplittingMode quad_splitting_mode;
        }

        public static class Notifications {
            public boolean has_cleared_donation_button;
            public boolean has_seen_donation_prompt;
        }

        public static class Debug {
            public boolean terrain_sorting_enabled;
        }
    }
}