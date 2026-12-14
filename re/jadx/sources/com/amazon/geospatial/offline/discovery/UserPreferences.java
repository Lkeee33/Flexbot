package com.amazon.geospatial.offline.discovery;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiscoveryManagerDataClasses.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/amazon/geospatial/offline/discovery/UserPreferences;", "", "noEvicts", "", "currentNetworkMode", "", "<init>", "(ZLjava/lang/String;)V", "getNoEvicts", "()Z", "getCurrentNetworkMode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UserPreferences {
    private final String currentNetworkMode;
    private final boolean noEvicts;

    public UserPreferences(boolean z2, String currentNetworkMode) {
        Intrinsics.checkNotNullParameter(currentNetworkMode, "currentNetworkMode");
        this.noEvicts = z2;
        this.currentNetworkMode = currentNetworkMode;
    }

    public static /* synthetic */ UserPreferences copy$default(UserPreferences userPreferences, boolean z2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = userPreferences.noEvicts;
        }
        if ((i2 & 2) != 0) {
            str = userPreferences.currentNetworkMode;
        }
        return userPreferences.copy(z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getNoEvicts() {
        return this.noEvicts;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentNetworkMode() {
        return this.currentNetworkMode;
    }

    public final UserPreferences copy(boolean noEvicts, String currentNetworkMode) {
        Intrinsics.checkNotNullParameter(currentNetworkMode, "currentNetworkMode");
        return new UserPreferences(noEvicts, currentNetworkMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserPreferences)) {
            return false;
        }
        UserPreferences userPreferences = (UserPreferences) other;
        return this.noEvicts == userPreferences.noEvicts && Intrinsics.areEqual(this.currentNetworkMode, userPreferences.currentNetworkMode);
    }

    public final String getCurrentNetworkMode() {
        return this.currentNetworkMode;
    }

    public final boolean getNoEvicts() {
        return this.noEvicts;
    }

    public int hashCode() {
        return this.currentNetworkMode.hashCode() + (Boolean.hashCode(this.noEvicts) * 31);
    }

    public String toString() {
        return "UserPreferences(noEvicts=" + this.noEvicts + ", currentNetworkMode=" + this.currentNetworkMode + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
