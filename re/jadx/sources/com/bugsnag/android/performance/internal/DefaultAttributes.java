package com.bugsnag.android.performance.internal;

import androidx.appcompat.widget.SuggestionsAdapter$$ExternalSyntheticOutline0;
import com.bugsnag.android.performance.internal.connectivity.NetworkType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultAttributeSource.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class DefaultAttributes {
    public final Boolean isInForeground;
    public final String networkSubType;
    public final NetworkType networkType;

    public DefaultAttributes(NetworkType networkType, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        this.networkType = networkType;
        this.networkSubType = str;
        this.isInForeground = bool;
    }

    public static DefaultAttributes copy$default(DefaultAttributes defaultAttributes, NetworkType networkType, String str, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            networkType = defaultAttributes.networkType;
        }
        if ((i2 & 2) != 0) {
            str = defaultAttributes.networkSubType;
        }
        if ((i2 & 4) != 0) {
            bool = defaultAttributes.isInForeground;
        }
        defaultAttributes.getClass();
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        return new DefaultAttributes(networkType, str, bool);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultAttributes)) {
            return false;
        }
        DefaultAttributes defaultAttributes = (DefaultAttributes) obj;
        return this.networkType == defaultAttributes.networkType && Intrinsics.areEqual(this.networkSubType, defaultAttributes.networkSubType) && Intrinsics.areEqual(this.isInForeground, defaultAttributes.isInForeground);
    }

    public final int hashCode() {
        int iHashCode = this.networkType.hashCode() * 31;
        String str = this.networkSubType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isInForeground;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DefaultAttributes(networkType=");
        sb.append(this.networkType);
        sb.append(", networkSubType=");
        sb.append(this.networkSubType);
        sb.append(", isInForeground=");
        return SuggestionsAdapter$$ExternalSyntheticOutline0.m(sb, this.isInForeground, ')');
    }
}
