package org.jetbrains.compose.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringResourcesUtils.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 1)
public final class StringItem$Value {
    public static final int $stable = 0;
    public final String text;

    public StringItem$Value(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
    }

    public static StringItem$Value copy$default(StringItem$Value stringItem$Value, String text, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            text = stringItem$Value.text;
        }
        stringItem$Value.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        return new StringItem$Value(text);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StringItem$Value) && Intrinsics.areEqual(this.text, ((StringItem$Value) obj).text);
    }

    public final int hashCode() {
        return this.text.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Value(text=", this.text, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
