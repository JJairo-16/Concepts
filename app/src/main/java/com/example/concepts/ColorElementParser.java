package com.example.concepts;

import android.util.SparseArray;

import androidx.annotation.ColorRes;
import androidx.annotation.Nullable;

/** Maps scene fill resources to the colors a player can select. */
final class ColorElementParser {
    private static final SparseArray<Color> SCENE_COLORS = new SparseArray<>(6);

    static {
        SCENE_COLORS.put(R.color.color_red, Color.RED);
        SCENE_COLORS.put(R.color.color_orange, Color.ORANGE);
        SCENE_COLORS.put(R.color.color_yellow, Color.YELLOW);
        SCENE_COLORS.put(R.color.color_green, Color.GREEN);
        SCENE_COLORS.put(R.color.color_blue, Color.BLUE);
        SCENE_COLORS.put(R.color.color_purple, Color.PURPLE);
    }

    /** Prevents construction of this utility class. */
    private ColorElementParser() {
    }

    /**
     * Returns the playable color assigned to a scene fill resource.
     *
     * @param fillId resource ID from a vector path's fill color
     * @return the assigned color, or {@code null} for a non-playable fill
     */
    @Nullable
    static Color fromSceneFill(@ColorRes int fillId) {
        return SCENE_COLORS.get(fillId);
    }
}
