package com.amazon.rabbit.android.routingFeedback.models.routing;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoutingFeedbackContextualData.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingFeedbackContextualDataPackage;", "", "packageId", "", "scannableId", "packageDimensions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPackageId", "()Ljava/lang/String;", "getScannableId", "getPackageDimensions", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RoutingFeedbackContextualDataPackage {
    private final String packageDimensions;
    private final String packageId;
    private final String scannableId;

    public RoutingFeedbackContextualDataPackage(String packageId, String scannableId, String str) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        this.packageId = packageId;
        this.scannableId = scannableId;
        this.packageDimensions = str;
    }

    public /* synthetic */ RoutingFeedbackContextualDataPackage(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ RoutingFeedbackContextualDataPackage copy$default(RoutingFeedbackContextualDataPackage routingFeedbackContextualDataPackage, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routingFeedbackContextualDataPackage.packageId;
        }
        if ((i2 & 2) != 0) {
            str2 = routingFeedbackContextualDataPackage.scannableId;
        }
        if ((i2 & 4) != 0) {
            str3 = routingFeedbackContextualDataPackage.packageDimensions;
        }
        return routingFeedbackContextualDataPackage.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageId() {
        return this.packageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageDimensions() {
        return this.packageDimensions;
    }

    public final RoutingFeedbackContextualDataPackage copy(String packageId, String scannableId, String packageDimensions) {
        Intrinsics.checkNotNullParameter(packageId, "packageId");
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        return new RoutingFeedbackContextualDataPackage(packageId, scannableId, packageDimensions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutingFeedbackContextualDataPackage)) {
            return false;
        }
        RoutingFeedbackContextualDataPackage routingFeedbackContextualDataPackage = (RoutingFeedbackContextualDataPackage) other;
        return Intrinsics.areEqual(this.packageId, routingFeedbackContextualDataPackage.packageId) && Intrinsics.areEqual(this.scannableId, routingFeedbackContextualDataPackage.scannableId) && Intrinsics.areEqual(this.packageDimensions, routingFeedbackContextualDataPackage.packageDimensions);
    }

    public final String getPackageDimensions() {
        return this.packageDimensions;
    }

    public final String getPackageId() {
        return this.packageId;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.packageId.hashCode() * 31, 31, this.scannableId);
        String str = this.packageDimensions;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.packageId;
        String str2 = this.scannableId;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("RoutingFeedbackContextualDataPackage(packageId=", str, ", scannableId=", str2, ", packageDimensions="), this.packageDimensions, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
