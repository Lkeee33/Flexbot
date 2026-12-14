package com.withpersona.sdk2.jsonlogic.string;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Trim.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class TrimArguments {

    /* JADX INFO: renamed from: char, reason: not valid java name */
    public final char f159char;
    public final TrimMode mode;
    public final String text;

    public TrimArguments(String text, char c2, TrimMode mode) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.text = text;
        this.f159char = c2;
        this.mode = mode;
    }

    public static TrimArguments copy$default(TrimArguments trimArguments, String text, char c2, TrimMode mode, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            text = trimArguments.text;
        }
        if ((i2 & 2) != 0) {
            c2 = trimArguments.f159char;
        }
        if ((i2 & 4) != 0) {
            mode = trimArguments.mode;
        }
        trimArguments.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(mode, "mode");
        return new TrimArguments(text, c2, mode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrimArguments)) {
            return false;
        }
        TrimArguments trimArguments = (TrimArguments) obj;
        return Intrinsics.areEqual(this.text, trimArguments.text) && this.f159char == trimArguments.f159char && Intrinsics.areEqual(this.mode, trimArguments.mode);
    }

    public final int hashCode() {
        return this.mode.hashCode() + ((Character.hashCode(this.f159char) + (this.text.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TrimArguments(text=" + this.text + ", char=" + this.f159char + ", mode=" + this.mode + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
