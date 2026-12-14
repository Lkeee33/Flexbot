package com.amazon.geospatial.poi;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvStationPointOfInterestInfo.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/geospatial/poi/EvPredictedAvailability;", "", "earliestEndOfSession", "", "latestEndOfSession", "averageEndOfSession", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEarliestEndOfSession", "()Ljava/lang/String;", "getLatestEndOfSession", "getAverageEndOfSession", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EvPredictedAvailability {
    private final String averageEndOfSession;
    private final String earliestEndOfSession;
    private final String latestEndOfSession;

    public EvPredictedAvailability() {
        this(null, null, null, 7, null);
    }

    public EvPredictedAvailability(String str, String str2, String str3) {
        this.earliestEndOfSession = str;
        this.latestEndOfSession = str2;
        this.averageEndOfSession = str3;
    }

    public /* synthetic */ EvPredictedAvailability(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ EvPredictedAvailability copy$default(EvPredictedAvailability evPredictedAvailability, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = evPredictedAvailability.earliestEndOfSession;
        }
        if ((i2 & 2) != 0) {
            str2 = evPredictedAvailability.latestEndOfSession;
        }
        if ((i2 & 4) != 0) {
            str3 = evPredictedAvailability.averageEndOfSession;
        }
        return evPredictedAvailability.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEarliestEndOfSession() {
        return this.earliestEndOfSession;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLatestEndOfSession() {
        return this.latestEndOfSession;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAverageEndOfSession() {
        return this.averageEndOfSession;
    }

    public final EvPredictedAvailability copy(String earliestEndOfSession, String latestEndOfSession, String averageEndOfSession) {
        return new EvPredictedAvailability(earliestEndOfSession, latestEndOfSession, averageEndOfSession);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvPredictedAvailability)) {
            return false;
        }
        EvPredictedAvailability evPredictedAvailability = (EvPredictedAvailability) other;
        return Intrinsics.areEqual(this.earliestEndOfSession, evPredictedAvailability.earliestEndOfSession) && Intrinsics.areEqual(this.latestEndOfSession, evPredictedAvailability.latestEndOfSession) && Intrinsics.areEqual(this.averageEndOfSession, evPredictedAvailability.averageEndOfSession);
    }

    public final String getAverageEndOfSession() {
        return this.averageEndOfSession;
    }

    public final String getEarliestEndOfSession() {
        return this.earliestEndOfSession;
    }

    public final String getLatestEndOfSession() {
        return this.latestEndOfSession;
    }

    public int hashCode() {
        String str = this.earliestEndOfSession;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.latestEndOfSession;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.averageEndOfSession;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.earliestEndOfSession;
        String str2 = this.latestEndOfSession;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("EvPredictedAvailability(earliestEndOfSession=", str, ", latestEndOfSession=", str2, ", averageEndOfSession="), this.averageEndOfSession, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
