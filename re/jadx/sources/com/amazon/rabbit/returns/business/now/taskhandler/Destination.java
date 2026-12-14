package com.amazon.rabbit.returns.business.now.taskhandler;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowTaskHandlerBuilder.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010JD\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/returns/business/now/taskhandler/Destination;", "", "addressName", "", "addressLine1", "addressLine2", "latitude", "", "longitude", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "getAddressName", "()Ljava/lang/String;", "getAddressLine1", "getAddressLine2", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lcom/amazon/rabbit/returns/business/now/taskhandler/Destination;", "equals", "", "other", "hashCode", "", "toString", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Destination {
    private final String addressLine1;
    private final String addressLine2;
    private final String addressName;
    private final Double latitude;
    private final Double longitude;

    public Destination(String addressName, String addressLine1, String addressLine2, Double d2, Double d3) {
        Intrinsics.checkNotNullParameter(addressName, "addressName");
        Intrinsics.checkNotNullParameter(addressLine1, "addressLine1");
        Intrinsics.checkNotNullParameter(addressLine2, "addressLine2");
        this.addressName = addressName;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.latitude = d2;
        this.longitude = d3;
    }

    public static /* synthetic */ Destination copy$default(Destination destination, String str, String str2, String str3, Double d2, Double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = destination.addressName;
        }
        if ((i2 & 2) != 0) {
            str2 = destination.addressLine1;
        }
        if ((i2 & 4) != 0) {
            str3 = destination.addressLine2;
        }
        if ((i2 & 8) != 0) {
            d2 = destination.latitude;
        }
        if ((i2 & 16) != 0) {
            d3 = destination.longitude;
        }
        Double d4 = d3;
        String str4 = str3;
        return destination.copy(str, str2, str4, d2, d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressName() {
        return this.addressName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressLine1() {
        return this.addressLine1;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressLine2() {
        return this.addressLine2;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    public final Destination copy(String addressName, String addressLine1, String addressLine2, Double latitude, Double longitude) {
        Intrinsics.checkNotNullParameter(addressName, "addressName");
        Intrinsics.checkNotNullParameter(addressLine1, "addressLine1");
        Intrinsics.checkNotNullParameter(addressLine2, "addressLine2");
        return new Destination(addressName, addressLine1, addressLine2, latitude, longitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Destination)) {
            return false;
        }
        Destination destination = (Destination) other;
        return Intrinsics.areEqual(this.addressName, destination.addressName) && Intrinsics.areEqual(this.addressLine1, destination.addressLine1) && Intrinsics.areEqual(this.addressLine2, destination.addressLine2) && Intrinsics.areEqual((Object) this.latitude, (Object) destination.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) destination.longitude);
    }

    public final String getAddressLine1() {
        return this.addressLine1;
    }

    public final String getAddressLine2() {
        return this.addressLine2;
    }

    public final String getAddressName() {
        return this.addressName;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.addressName.hashCode() * 31, 31, this.addressLine1), 31, this.addressLine2);
        Double d2 = this.latitude;
        int iHashCode = (iM + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        return iHashCode + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        String str = this.addressName;
        String str2 = this.addressLine1;
        String str3 = this.addressLine2;
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("Destination(addressName=", str, ", addressLine1=", str2, ", addressLine2=");
        sbM.append(str3);
        sbM.append(", latitude=");
        sbM.append(d2);
        sbM.append(", longitude=");
        sbM.append(d3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
