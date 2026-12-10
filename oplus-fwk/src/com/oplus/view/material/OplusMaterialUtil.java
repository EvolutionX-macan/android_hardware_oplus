package com.oplus.view.material;

import android.view.View;

import java.util.Set;

/**
 * COUI uses these for its caustic shadow and material effects when
 * ro.build.version.oplus.api is 40 or later. The ColorOS renderer behind
 * them is absent, so report every effect as unsupported and COUI skips it.
 */
public final class OplusMaterialUtil {
    private OplusMaterialUtil() {}

    public static boolean setBaseParams(View view, OplusMaterialBaseParams params) {
        return false;
    }

    public static boolean setCornerParams(View view, OplusMaterialCornerParams params) {
        return false;
    }

    public static boolean setEdgeParams(View view, OplusMaterialEdgeParams params) {
        return false;
    }

    public static boolean setMetaBallChain(View view, Set<View> chain) {
        return false;
    }

    public static boolean setMetaBallChain(Set<View> chain) {
        return false;
    }

    public static boolean setMetaBallParams(View view, OplusMaterialMetaBallParams params) {
        return false;
    }

    public static boolean setOutlineCausticShadowColor(View view, int color) {
        return false;
    }

    public static boolean setOutlineCausticShadowLayout(View view, int left, int top, int right,
            int bottom) {
        return false;
    }

    public static boolean setOutlineCausticShadowParams(View view, float a, float b, float c,
            float d, float e, float f) {
        return false;
    }

    public static boolean setShadowParams(View view, OplusMaterialShadowParams params) {
        return false;
    }
}
