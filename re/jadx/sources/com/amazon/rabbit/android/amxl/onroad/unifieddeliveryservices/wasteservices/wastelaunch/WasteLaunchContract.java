package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wastelaunch;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WasteLaunchContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/wasteservices/wastelaunch/WasteLaunchContract;", "", "title", "", "numberOfPackageDelivered", "centerHeader", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getNumberOfPackageDelivered", "getCenterHeader", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WasteLaunchContract {
    private final String centerHeader;
    private final String numberOfPackageDelivered;
    private final String title;

    public WasteLaunchContract(String title, String numberOfPackageDelivered, String centerHeader) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(numberOfPackageDelivered, "numberOfPackageDelivered");
        Intrinsics.checkNotNullParameter(centerHeader, "centerHeader");
        this.title = title;
        this.numberOfPackageDelivered = numberOfPackageDelivered;
        this.centerHeader = centerHeader;
    }

    public static /* synthetic */ WasteLaunchContract copy$default(WasteLaunchContract wasteLaunchContract, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = wasteLaunchContract.title;
        }
        if ((i2 & 2) != 0) {
            str2 = wasteLaunchContract.numberOfPackageDelivered;
        }
        if ((i2 & 4) != 0) {
            str3 = wasteLaunchContract.centerHeader;
        }
        return wasteLaunchContract.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNumberOfPackageDelivered() {
        return this.numberOfPackageDelivered;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCenterHeader() {
        return this.centerHeader;
    }

    public final WasteLaunchContract copy(String title, String numberOfPackageDelivered, String centerHeader) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(numberOfPackageDelivered, "numberOfPackageDelivered");
        Intrinsics.checkNotNullParameter(centerHeader, "centerHeader");
        return new WasteLaunchContract(title, numberOfPackageDelivered, centerHeader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WasteLaunchContract)) {
            return false;
        }
        WasteLaunchContract wasteLaunchContract = (WasteLaunchContract) other;
        return Intrinsics.areEqual(this.title, wasteLaunchContract.title) && Intrinsics.areEqual(this.numberOfPackageDelivered, wasteLaunchContract.numberOfPackageDelivered) && Intrinsics.areEqual(this.centerHeader, wasteLaunchContract.centerHeader);
    }

    public final String getCenterHeader() {
        return this.centerHeader;
    }

    public final String getNumberOfPackageDelivered() {
        return this.numberOfPackageDelivered;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.centerHeader.hashCode() + c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.numberOfPackageDelivered);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.numberOfPackageDelivered;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("WasteLaunchContract(title=", str, ", numberOfPackageDelivered=", str2, ", centerHeader="), this.centerHeader, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
