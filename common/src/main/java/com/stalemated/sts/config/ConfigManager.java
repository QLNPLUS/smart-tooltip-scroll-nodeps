package com.stalemated.sts.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.stalemated.sts.lib.util.math.MathUtils;
import com.stalemated.sts.lib.helper.PlatformHelper;
import com.stalemated.sts.scroll.easing.ScrollEasingStyle;
import com.stalemated.sts.resize.TitleOverflowMode;

import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.Map;

import static com.stalemated.sts.SmartTooltipScrollClient.LOGGER;

/**
 * Plain JSON config. This fork replaced the YACL/S-Lib config backends with a file only config so
 * that the mod has no library prerequisites; edit {@code config/smart-tooltip-scroll.json} and
 * restart the game.
 */
public final class ConfigManager {

    private static final String FILE_NAME = "smart-tooltip-scroll.json";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    private static final Map<String, String> COMMENTS = new LinkedHashMap<>();

    static {
        COMMENTS.put("custom_tooltip_dimensions", "If custom Tooltip dimensions are enabled.");
        COMMENTS.put("title_overflow_mode", "How to handle long tooltip titles that exceed the maximum tooltip width. Accepts: TRUNCATE, WRAP, SCROLL");
        COMMENTS.put("max_height_percentage", "Maximum percentage of the Minecraft window allowed as the tooltip height. 0 to 100.");
        COMMENTS.put("max_width_percentage", "Maximum percentage of the Minecraft window allowed as the tooltip width. 0 to 100.");
        COMMENTS.put("scroll_easing_style", "The style of the scroll animation. Accepts: CLASSIC, SMOOTH, SNAPPY");
        COMMENTS.put("lock_container_scrolling", "If scrolling in different containers is disabled while scrolling on a tooltip. You probably don't want to disable this.");
        COMMENTS.put("lines_per_scroll", "Number of lines scrolled per mouse wheel scroll. 0.5 to 5.0.");
        COMMENTS.put("title_centering", "If the item's title gets automatically centered in the tooltip.");
        COMMENTS.put("title_scroll_speed", "The tooltip title's scroll speed when Title Overflow mode is set to 'SCROLL', higher is faster. 1.0 to 100.0.");
        COMMENTS.put("title_scroll_pause_time_ms", "The elapsed time in ms while the scrolling motion is paused when Title Overflow mode is set to 'SCROLL'. 0 to 5000.");
        COMMENTS.put("obscure_compat", "If compatibility with Obscure Tooltips is enabled.");
        COMMENTS.put("tooltip_overhaul_compat", "If compatibility with Tooltip Overhaul is enabled.");
        COMMENTS.put("scroll_smoothness", "Smoothness of the tooltip scroll animation. 0.0 is instant, 1.0 is very smooth.");
    }

    private static STSConfig config = new STSConfig();

    public static boolean configLoadFailed = false;

    private ConfigManager() {}

    public static void register() {
        load();
    }

    public static STSConfig getConfig() {
        return config;
    }

    private static Path configPath() {
        return PlatformHelper.INSTANCE.getConfigDir().resolve(FILE_NAME);
    }

    private static void load() {
        Path path = configPath();

        if (!Files.exists(path)) {
            save();
            return;
        }

        STSConfig loaded = null;
        try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            loaded = GSON.fromJson(reader, STSConfig.class);
        } catch (Exception e) {
            configLoadFailed = true;
            LOGGER.error("Failed to read {}, using defaults.", FILE_NAME, e);
            backupBrokenConfig(path);
        }

        if (loaded == null) {
            if (!configLoadFailed) save();
            return;
        }

        config = loaded;
        sanitize(config);

        // Rewrite the file so it always lists every option, including ones a newer build added.
        save();
    }

    private static void backupBrokenConfig(Path path) {
        Path backup = path.resolveSibling("smart-tooltip-scroll.broken.json");
        try {
            Files.copy(path, backup, StandardCopyOption.REPLACE_EXISTING);
            LOGGER.error("A copy of the unreadable config was saved to {}.", backup.getFileName());
        } catch (Exception e) {
            LOGGER.error("Failed to back up the unreadable config.", e);
        }
    }

    /** Keeps values that were edited by hand inside the ranges the old config screen enforced. */
    private static void sanitize(STSConfig cfg) {
        cfg.max_height_percentage = MathUtils.clamp(cfg.max_height_percentage, 0, 100);
        cfg.max_width_percentage = MathUtils.clamp(cfg.max_width_percentage, 0, 100);
        cfg.scroll_smoothness = MathUtils.clamp(cfg.scroll_smoothness, 0.0f, 1.0f);
        cfg.lines_per_scroll = MathUtils.clamp(cfg.lines_per_scroll, 0.5f, 5.0f);
        cfg.title_scroll_speed = MathUtils.clamp(cfg.title_scroll_speed, 1.0, 100.0);
        cfg.title_scroll_pause_time_ms = MathUtils.clamp(cfg.title_scroll_pause_time_ms, 0, 5000);
        if (cfg.scroll_easing_style == null) cfg.scroll_easing_style = ScrollEasingStyle.SMOOTH;
        if (cfg.title_overflow_mode == null) cfg.title_overflow_mode = TitleOverflowMode.SCROLL;
    }

    public static void save() {
        Path path = configPath();
        sanitize(config);

        JsonObject root = new JsonObject();
        JsonObject comments = new JsonObject();
        COMMENTS.forEach(comments::addProperty);
        root.add("_comments", comments);
        GSON.toJsonTree(config).getAsJsonObject().entrySet().forEach(entry -> root.add(entry.getKey(), entry.getValue()));

        try {
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                GSON.toJson(root, writer);
            }
        } catch (Exception e) {
            LOGGER.error("Failed to write {}.", FILE_NAME, e);
        }
    }
}
