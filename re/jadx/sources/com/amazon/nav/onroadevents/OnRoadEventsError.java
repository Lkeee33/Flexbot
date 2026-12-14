package com.amazon.nav.onroadevents;

import a.c$$ExternalSyntheticOutline0;
import android.location.Location;
import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnRoadEventsError.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u0010\u001a\u00020\u0005H\u0096\u0080\u0004J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/nav/onroadevents/OnRoadEventsError;", "", "type", "Lcom/amazon/nav/onroadevents/OnRoadEventsErrorType;", "message", "", "location", "Landroid/location/Location;", "<init>", "(Lcom/amazon/nav/onroadevents/OnRoadEventsErrorType;Ljava/lang/String;Landroid/location/Location;)V", "getType", "()Lcom/amazon/nav/onroadevents/OnRoadEventsErrorType;", "getMessage", "()Ljava/lang/String;", "getLocation", "()Landroid/location/Location;", "toString", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OnRoadEventsError {
    private final Location location;
    private final String message;
    private final OnRoadEventsErrorType type;

    public OnRoadEventsError(OnRoadEventsErrorType type, String message, Location location) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        this.type = type;
        this.message = message;
        this.location = location;
    }

    public static /* synthetic */ OnRoadEventsError copy$default(OnRoadEventsError onRoadEventsError, OnRoadEventsErrorType onRoadEventsErrorType, String str, Location location, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            onRoadEventsErrorType = onRoadEventsError.type;
        }
        if ((i2 & 2) != 0) {
            str = onRoadEventsError.message;
        }
        if ((i2 & 4) != 0) {
            location = onRoadEventsError.location;
        }
        return onRoadEventsError.copy(onRoadEventsErrorType, str, location);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OnRoadEventsErrorType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    public final OnRoadEventsError copy(OnRoadEventsErrorType type, String message, Location location) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        return new OnRoadEventsError(type, message, location);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnRoadEventsError)) {
            return false;
        }
        OnRoadEventsError onRoadEventsError = (OnRoadEventsError) other;
        return this.type == onRoadEventsError.type && Intrinsics.areEqual(this.message, onRoadEventsError.message) && Intrinsics.areEqual(this.location, onRoadEventsError.location);
    }

    public final Location getLocation() {
        return this.location;
    }

    public final String getMessage() {
        return this.message;
    }

    public final OnRoadEventsErrorType getType() {
        return this.type;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.message);
        Location location = this.location;
        return iM + (location == null ? 0 : location.hashCode());
    }

    public String toString() {
        String str = this.message;
        Location location = this.location;
        if (location == null) {
            return str;
        }
        return ((Object) str) + DatePickerDefaults$$ExternalSyntheticOutline0.m(" : lat %.4f, lon %.4f", "format(...)", 2, new Object[]{Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude())});
    }
}
