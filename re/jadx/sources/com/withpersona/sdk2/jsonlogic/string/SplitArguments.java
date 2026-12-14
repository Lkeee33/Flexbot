package com.withpersona.sdk2.jsonlogic.string;

import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Split.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class SplitArguments {
    public final List<Object> delimiters;
    public final String text;

    public SplitArguments(String text, List<? extends Object> delimiters) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        this.text = text;
        this.delimiters = delimiters;
    }

    public static SplitArguments copy$default(SplitArguments splitArguments, String text, List delimiters, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            text = splitArguments.text;
        }
        if ((i2 & 2) != 0) {
            delimiters = splitArguments.delimiters;
        }
        splitArguments.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        return new SplitArguments(text, delimiters);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitArguments)) {
            return false;
        }
        SplitArguments splitArguments = (SplitArguments) obj;
        return Intrinsics.areEqual(this.text, splitArguments.text) && Intrinsics.areEqual(this.delimiters, splitArguments.delimiters);
    }

    public final int hashCode() {
        return this.delimiters.hashCode() + (this.text.hashCode() * 31);
    }

    public final String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("SplitArguments(text=", this.text, ", delimiters=", CrashDetailKeys.CLOSED_PARENTHESIS, this.delimiters);
    }
}
