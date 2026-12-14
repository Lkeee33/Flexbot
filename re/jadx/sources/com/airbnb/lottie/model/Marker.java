package com.airbnb.lottie.model;

/* JADX INFO: loaded from: classes22.dex */
public final class Marker {
    private static String CARRIAGE_RETURN = "\r";
    public final float durationFrames;
    public final String name;
    public final float startFrame;

    public Marker(String str, float f2, float f3) {
        this.name = str;
        this.durationFrames = f3;
        this.startFrame = f2;
    }

    public final boolean matchesName(String str) {
        String str2 = this.name;
        if (str2.equalsIgnoreCase(str)) {
            return true;
        }
        return str2.endsWith(CARRIAGE_RETURN) && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str);
    }
}
