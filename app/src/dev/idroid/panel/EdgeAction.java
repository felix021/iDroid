// SPDX-License-Identifier: GPL-3.0-or-later
package dev.idroid.panel;

final class EdgeAction {
    static final String LEFT = "swipe-left-edge", RIGHT = "swipe-right-edge";
    static final int HOME = 0, BACK = 1, TOUCH = 2;

    static int checked(int action) {
        return action >= HOME && action <= TOUCH ? action : HOME;
    }

    // Only recognize a full, uncancelled swipe if Android left it to the panel.
    static boolean inward(float start, float y, float x, float endY, float width, float density) {
        if (start < 0 || start > width || width <= 0 || density <= 0) return false;
        float dx = x - start;
        return Math.abs(dx) >= 56 * density && Math.abs(dx) > 2 * Math.abs(endY - y)
                && (dx > 0 ? start <= 14 * density : width - start <= 14 * density);
    }
}
