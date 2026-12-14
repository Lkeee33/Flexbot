package aws.smithy.kotlin.runtime.util;

import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Platform.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class OperatingSystem {
    public final OsFamily family;
    public final String version;

    public OperatingSystem(OsFamily family, String str) {
        Intrinsics.checkNotNullParameter(family, "family");
        this.family = family;
        this.version = str;
    }

    public static OperatingSystem copy$default(OperatingSystem operatingSystem, OsFamily family, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            family = operatingSystem.family;
        }
        if ((i2 & 2) != 0) {
            str = operatingSystem.version;
        }
        operatingSystem.getClass();
        Intrinsics.checkNotNullParameter(family, "family");
        return new OperatingSystem(family, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperatingSystem)) {
            return false;
        }
        OperatingSystem operatingSystem = (OperatingSystem) obj;
        return this.family == operatingSystem.family && Intrinsics.areEqual(this.version, operatingSystem.version);
    }

    public final int hashCode() {
        int iHashCode = this.family.hashCode() * 31;
        String str = this.version;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperatingSystem(family=");
        sb.append(this.family);
        sb.append(", version=");
        return TwilightCalculator$$ExternalSyntheticOutline0.m(')', this.version, sb);
    }
}
