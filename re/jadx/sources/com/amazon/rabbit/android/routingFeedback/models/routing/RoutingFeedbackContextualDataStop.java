package com.amazon.rabbit.android.routingFeedback.models.routing;

import a.Z$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.feedback.dao.FeedbackDaoConstants;
import com.amazon.rabbit.android.data.stops.MagicStopsDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoutingFeedbackContextualData.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingFeedbackContextualDataStop;", "", "stopId", "", "addressId", FeedbackDaoConstants.COL_ADDRESS_TYPE, MagicStopsDaoConstants.TABLE_SUBSTOPS, "", "Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingFeedbackContextualDataSubstop;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getStopId", "()Ljava/lang/String;", "getAddressId", "getAddressType", "getSubstops", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RoutingFeedbackContextualDataStop {
    private final String addressId;
    private final String addressType;
    private final String stopId;
    private final List<RoutingFeedbackContextualDataSubstop> substops;

    public RoutingFeedbackContextualDataStop(String str, String str2, String str3, List<RoutingFeedbackContextualDataSubstop> list) {
        this.stopId = str;
        this.addressId = str2;
        this.addressType = str3;
        this.substops = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoutingFeedbackContextualDataStop copy$default(RoutingFeedbackContextualDataStop routingFeedbackContextualDataStop, String str, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routingFeedbackContextualDataStop.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = routingFeedbackContextualDataStop.addressId;
        }
        if ((i2 & 4) != 0) {
            str3 = routingFeedbackContextualDataStop.addressType;
        }
        if ((i2 & 8) != 0) {
            list = routingFeedbackContextualDataStop.substops;
        }
        return routingFeedbackContextualDataStop.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressType() {
        return this.addressType;
    }

    public final List<RoutingFeedbackContextualDataSubstop> component4() {
        return this.substops;
    }

    public final RoutingFeedbackContextualDataStop copy(String stopId, String addressId, String addressType, List<RoutingFeedbackContextualDataSubstop> substops) {
        return new RoutingFeedbackContextualDataStop(stopId, addressId, addressType, substops);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutingFeedbackContextualDataStop)) {
            return false;
        }
        RoutingFeedbackContextualDataStop routingFeedbackContextualDataStop = (RoutingFeedbackContextualDataStop) other;
        return Intrinsics.areEqual(this.stopId, routingFeedbackContextualDataStop.stopId) && Intrinsics.areEqual(this.addressId, routingFeedbackContextualDataStop.addressId) && Intrinsics.areEqual(this.addressType, routingFeedbackContextualDataStop.addressType) && Intrinsics.areEqual(this.substops, routingFeedbackContextualDataStop.substops);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getAddressType() {
        return this.addressType;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final List<RoutingFeedbackContextualDataSubstop> getSubstops() {
        return this.substops;
    }

    public int hashCode() {
        String str = this.stopId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.addressId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<RoutingFeedbackContextualDataSubstop> list = this.substops;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.addressId;
        return Z$$ExternalSyntheticOutline0.m(this.addressType, ", substops=", CrashDetailKeys.CLOSED_PARENTHESIS, MetricSchema$$ExternalSyntheticOutline2.m("RoutingFeedbackContextualDataStop(stopId=", str, ", addressId=", str2, ", addressType="), this.substops);
    }
}
