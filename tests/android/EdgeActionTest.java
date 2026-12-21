// SPDX-License-Identifier: GPL-3.0-or-later
package dev.idroid.panel;

public final class EdgeActionTest {
    public static void main(String[] args) {
        for (float d : new float[]{1, 2, 3, 3.5f}) {
            float w = 360 * d;
            if (!EdgeAction.inward(8*d, 100*d, 80*d, 105*d, w, d)
                    || !EdgeAction.inward(w-8*d, 100*d, w-80*d, 105*d, w, d))
                throw new AssertionError("left/right");
            if (EdgeAction.inward(30*d, 0, 110*d, 0, w, d)
                    || EdgeAction.inward(0, 0, 55*d, 0, w, d)
                    || EdgeAction.inward(w, 0, w-80*d, 100*d, w, d)
                    || EdgeAction.inward(-1, 0, w, 0, w, d))
                throw new AssertionError("ordinary touch");
        }
        for (int i = 0; i < 3; i++) if (EdgeAction.checked(i) != i) throw new AssertionError();
        if (EdgeAction.checked(-1) != EdgeAction.HOME || EdgeAction.checked(3) != EdgeAction.HOME)
            throw new AssertionError("unknown action");
    }
}
