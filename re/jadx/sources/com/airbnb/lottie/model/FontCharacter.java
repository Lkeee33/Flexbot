package com.airbnb.lottie.model;

import a.c$$ExternalSyntheticOutline0;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes22.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class FontCharacter {
    public final char character;
    public final String fontFamily;
    public final ArrayList shapes;
    public final String style;
    public final double width;

    public FontCharacter(ArrayList arrayList, char c2, double d2, String str, String str2) {
        this.shapes = arrayList;
        this.character = c2;
        this.width = d2;
        this.style = str;
        this.fontFamily = str2;
    }

    public static int hashFor(char c2, String str, String str2) {
        return str2.hashCode() + c$$ExternalSyntheticOutline0.m(c2 * 31, 31, str);
    }

    public final int hashCode() {
        return hashFor(this.character, this.fontFamily, this.style);
    }
}
