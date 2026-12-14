package org.jetbrains.compose.resources;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.plural.PluralCategory;

/* JADX INFO: compiled from: StringResourcesUtils.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 0)
public final class StringItem$Plurals {
    public static final int $stable = 8;
    public final Map<PluralCategory, String> items;

    public StringItem$Plurals(Map<PluralCategory, String> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    public static StringItem$Plurals copy$default(StringItem$Plurals stringItem$Plurals, Map items, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            items = stringItem$Plurals.items;
        }
        stringItem$Plurals.getClass();
        Intrinsics.checkNotNullParameter(items, "items");
        return new StringItem$Plurals(items);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StringItem$Plurals) && Intrinsics.areEqual(this.items, ((StringItem$Plurals) obj).items);
    }

    public final int hashCode() {
        return this.items.hashCode();
    }

    public final String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("Plurals(items=", CrashDetailKeys.CLOSED_PARENTHESIS, this.items);
    }
}
