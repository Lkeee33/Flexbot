package com.amazon.rabbit.android.routingFeedback.models.routing;

import a.D$$ExternalSyntheticOutline0;
import com.amazon.identity.auth.device.api.MultipleAccountManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoutingFeedbackContextualData.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingFeedbackContextualDataSubstop;", "", "substopAddressId", "", "substopDoorstepGeocode", "Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingLocation;", MultipleAccountManager.SessionPackageMappingType.JSON_KEY_SESSION_PACKAGE_MAPPING_PACKAGES, "", "Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingFeedbackContextualDataPackage;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingLocation;Ljava/util/List;)V", "getSubstopAddressId", "()Ljava/lang/String;", "getSubstopDoorstepGeocode", "()Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingLocation;", "getPackages", "()Ljava/util/List;", "setPackages", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RoutingFeedbackContextualDataSubstop {
    private List<RoutingFeedbackContextualDataPackage> packages;
    private final String substopAddressId;
    private final RoutingLocation substopDoorstepGeocode;

    public RoutingFeedbackContextualDataSubstop(String str, RoutingLocation routingLocation, List<RoutingFeedbackContextualDataPackage> list) {
        this.substopAddressId = str;
        this.substopDoorstepGeocode = routingLocation;
        this.packages = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoutingFeedbackContextualDataSubstop copy$default(RoutingFeedbackContextualDataSubstop routingFeedbackContextualDataSubstop, String str, RoutingLocation routingLocation, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routingFeedbackContextualDataSubstop.substopAddressId;
        }
        if ((i2 & 2) != 0) {
            routingLocation = routingFeedbackContextualDataSubstop.substopDoorstepGeocode;
        }
        if ((i2 & 4) != 0) {
            list = routingFeedbackContextualDataSubstop.packages;
        }
        return routingFeedbackContextualDataSubstop.copy(str, routingLocation, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubstopAddressId() {
        return this.substopAddressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoutingLocation getSubstopDoorstepGeocode() {
        return this.substopDoorstepGeocode;
    }

    public final List<RoutingFeedbackContextualDataPackage> component3() {
        return this.packages;
    }

    public final RoutingFeedbackContextualDataSubstop copy(String substopAddressId, RoutingLocation substopDoorstepGeocode, List<RoutingFeedbackContextualDataPackage> packages) {
        return new RoutingFeedbackContextualDataSubstop(substopAddressId, substopDoorstepGeocode, packages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutingFeedbackContextualDataSubstop)) {
            return false;
        }
        RoutingFeedbackContextualDataSubstop routingFeedbackContextualDataSubstop = (RoutingFeedbackContextualDataSubstop) other;
        return Intrinsics.areEqual(this.substopAddressId, routingFeedbackContextualDataSubstop.substopAddressId) && Intrinsics.areEqual(this.substopDoorstepGeocode, routingFeedbackContextualDataSubstop.substopDoorstepGeocode) && Intrinsics.areEqual(this.packages, routingFeedbackContextualDataSubstop.packages);
    }

    public final List<RoutingFeedbackContextualDataPackage> getPackages() {
        return this.packages;
    }

    public final String getSubstopAddressId() {
        return this.substopAddressId;
    }

    public final RoutingLocation getSubstopDoorstepGeocode() {
        return this.substopDoorstepGeocode;
    }

    public int hashCode() {
        String str = this.substopAddressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        RoutingLocation routingLocation = this.substopDoorstepGeocode;
        int iHashCode2 = (iHashCode + (routingLocation == null ? 0 : routingLocation.hashCode())) * 31;
        List<RoutingFeedbackContextualDataPackage> list = this.packages;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setPackages(List<RoutingFeedbackContextualDataPackage> list) {
        this.packages = list;
    }

    public String toString() {
        String str = this.substopAddressId;
        RoutingLocation routingLocation = this.substopDoorstepGeocode;
        List<RoutingFeedbackContextualDataPackage> list = this.packages;
        StringBuilder sb = new StringBuilder("RoutingFeedbackContextualDataSubstop(substopAddressId=");
        sb.append(str);
        sb.append(", substopDoorstepGeocode=");
        sb.append(routingLocation);
        sb.append(", packages=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
