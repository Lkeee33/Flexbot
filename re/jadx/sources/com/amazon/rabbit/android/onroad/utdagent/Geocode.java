package com.amazon.rabbit.android.onroad.utdagent;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UTDAgentModels.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/onroad/utdagent/Geocode;", "", "longitude", "", "latitude", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLongitude", "()Ljava/lang/String;", "getLatitude", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Geocode {
    private final String latitude;
    private final String longitude;

    public Geocode(String str, String str2) {
        this.longitude = str;
        this.latitude = str2;
    }

    public static /* synthetic */ Geocode copy$default(Geocode geocode, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = geocode.longitude;
        }
        if ((i2 & 2) != 0) {
            str2 = geocode.latitude;
        }
        return geocode.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLatitude() {
        return this.latitude;
    }

    public final Geocode copy(String longitude, String latitude) {
        return new Geocode(longitude, latitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Geocode)) {
            return false;
        }
        Geocode geocode = (Geocode) other;
        return Intrinsics.areEqual(this.longitude, geocode.longitude) && Intrinsics.areEqual(this.latitude, geocode.latitude);
    }

    public final String getLatitude() {
        return this.latitude;
    }

    public final String getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        String str = this.longitude;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.latitude;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("Geocode(longitude=", this.longitude, ", latitude=", this.latitude, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
