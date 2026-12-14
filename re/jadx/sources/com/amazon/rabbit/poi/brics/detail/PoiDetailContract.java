package com.amazon.rabbit.poi.brics.detail;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiDetailContract.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/poi/brics/detail/PoiDetailContract;", "", "name", "", "amenities", "hours", "drivingTime", "drivingDistance", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getAmenities", "getHours", "getDrivingTime", "getDrivingDistance", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PoiDetailContract {
    private final String amenities;
    private final String drivingDistance;
    private final String drivingTime;
    private final String hours;
    private final String name;

    public PoiDetailContract(String name, String amenities, String hours, String drivingTime, String drivingDistance) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amenities, "amenities");
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(drivingTime, "drivingTime");
        Intrinsics.checkNotNullParameter(drivingDistance, "drivingDistance");
        this.name = name;
        this.amenities = amenities;
        this.hours = hours;
        this.drivingTime = drivingTime;
        this.drivingDistance = drivingDistance;
    }

    public static /* synthetic */ PoiDetailContract copy$default(PoiDetailContract poiDetailContract, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = poiDetailContract.name;
        }
        if ((i2 & 2) != 0) {
            str2 = poiDetailContract.amenities;
        }
        if ((i2 & 4) != 0) {
            str3 = poiDetailContract.hours;
        }
        if ((i2 & 8) != 0) {
            str4 = poiDetailContract.drivingTime;
        }
        if ((i2 & 16) != 0) {
            str5 = poiDetailContract.drivingDistance;
        }
        String str6 = str5;
        String str7 = str3;
        return poiDetailContract.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAmenities() {
        return this.amenities;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHours() {
        return this.hours;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDrivingTime() {
        return this.drivingTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDrivingDistance() {
        return this.drivingDistance;
    }

    public final PoiDetailContract copy(String name, String amenities, String hours, String drivingTime, String drivingDistance) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(amenities, "amenities");
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(drivingTime, "drivingTime");
        Intrinsics.checkNotNullParameter(drivingDistance, "drivingDistance");
        return new PoiDetailContract(name, amenities, hours, drivingTime, drivingDistance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PoiDetailContract)) {
            return false;
        }
        PoiDetailContract poiDetailContract = (PoiDetailContract) other;
        return Intrinsics.areEqual(this.name, poiDetailContract.name) && Intrinsics.areEqual(this.amenities, poiDetailContract.amenities) && Intrinsics.areEqual(this.hours, poiDetailContract.hours) && Intrinsics.areEqual(this.drivingTime, poiDetailContract.drivingTime) && Intrinsics.areEqual(this.drivingDistance, poiDetailContract.drivingDistance);
    }

    public final String getAmenities() {
        return this.amenities;
    }

    public final String getDrivingDistance() {
        return this.drivingDistance;
    }

    public final String getDrivingTime() {
        return this.drivingTime;
    }

    public final String getHours() {
        return this.hours;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.drivingDistance.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.amenities), 31, this.hours), 31, this.drivingTime);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.amenities;
        String str3 = this.hours;
        String str4 = this.drivingTime;
        String str5 = this.drivingDistance;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PoiDetailContract(name=", str, ", amenities=", str2, ", hours=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", drivingTime=", str4, ", drivingDistance=");
        return G$$ExternalSyntheticOutline0.m(sbM, str5, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
