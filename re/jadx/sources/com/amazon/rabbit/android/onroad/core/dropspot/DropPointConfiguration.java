package com.amazon.rabbit.android.onroad.core.dropspot;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.lasthundredyards.models.Location;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DropPointConfiguration.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/dropspot/DropPointConfiguration;", "", "hasDropPointCard", "", "location", "Lcom/amazon/rabbit/lasthundredyards/models/Location;", "title", "", "fallbackSubstopId", "<init>", "(ZLcom/amazon/rabbit/lasthundredyards/models/Location;Ljava/lang/String;Ljava/lang/String;)V", "getHasDropPointCard", "()Z", "getLocation", "()Lcom/amazon/rabbit/lasthundredyards/models/Location;", "getTitle", "()Ljava/lang/String;", "getFallbackSubstopId", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DropPointConfiguration {
    private final String fallbackSubstopId;
    private final boolean hasDropPointCard;
    private final Location location;
    private final String title;

    public DropPointConfiguration(boolean z2, Location location, String title, String fallbackSubstopId) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(fallbackSubstopId, "fallbackSubstopId");
        this.hasDropPointCard = z2;
        this.location = location;
        this.title = title;
        this.fallbackSubstopId = fallbackSubstopId;
    }

    public /* synthetic */ DropPointConfiguration(boolean z2, Location location, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, location, str, str2);
    }

    public static /* synthetic */ DropPointConfiguration copy$default(DropPointConfiguration dropPointConfiguration, boolean z2, Location location, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = dropPointConfiguration.hasDropPointCard;
        }
        if ((i2 & 2) != 0) {
            location = dropPointConfiguration.location;
        }
        if ((i2 & 4) != 0) {
            str = dropPointConfiguration.title;
        }
        if ((i2 & 8) != 0) {
            str2 = dropPointConfiguration.fallbackSubstopId;
        }
        return dropPointConfiguration.copy(z2, location, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getHasDropPointCard() {
        return this.hasDropPointCard;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFallbackSubstopId() {
        return this.fallbackSubstopId;
    }

    public final DropPointConfiguration copy(boolean hasDropPointCard, Location location, String title, String fallbackSubstopId) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(fallbackSubstopId, "fallbackSubstopId");
        return new DropPointConfiguration(hasDropPointCard, location, title, fallbackSubstopId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropPointConfiguration)) {
            return false;
        }
        DropPointConfiguration dropPointConfiguration = (DropPointConfiguration) other;
        return this.hasDropPointCard == dropPointConfiguration.hasDropPointCard && Intrinsics.areEqual(this.location, dropPointConfiguration.location) && Intrinsics.areEqual(this.title, dropPointConfiguration.title) && Intrinsics.areEqual(this.fallbackSubstopId, dropPointConfiguration.fallbackSubstopId);
    }

    public final String getFallbackSubstopId() {
        return this.fallbackSubstopId;
    }

    public final boolean getHasDropPointCard() {
        return this.hasDropPointCard;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.fallbackSubstopId.hashCode() + c$$ExternalSyntheticOutline0.m((this.location.hashCode() + (Boolean.hashCode(this.hasDropPointCard) * 31)) * 31, 31, this.title);
    }

    public String toString() {
        boolean z2 = this.hasDropPointCard;
        Location location = this.location;
        String str = this.title;
        String str2 = this.fallbackSubstopId;
        StringBuilder sb = new StringBuilder("DropPointConfiguration(hasDropPointCard=");
        sb.append(z2);
        sb.append(", location=");
        sb.append(location);
        sb.append(", title=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str, ", fallbackSubstopId=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
