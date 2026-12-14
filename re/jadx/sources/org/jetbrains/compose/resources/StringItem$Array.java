package org.jetbrains.compose.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringResourcesUtils.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 0)
public final class StringItem$Array {
    public static final int $stable = 8;
    public final List<String> items;

    public StringItem$Array(List<String> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
    }

    public static StringItem$Array copy$default(StringItem$Array stringItem$Array, List items, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            items = stringItem$Array.items;
        }
        stringItem$Array.getClass();
        Intrinsics.checkNotNullParameter(items, "items");
        return new StringItem$Array(items);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StringItem$Array) && Intrinsics.areEqual(this.items, ((StringItem$Array) obj).items);
    }

    public final int hashCode() {
        return this.items.hashCode();
    }

    public final String toString() {
        return j$a$$ExternalSyntheticOutline1.m("Array(items=", CrashDetailKeys.CLOSED_PARENTHESIS, this.items);
    }
}
