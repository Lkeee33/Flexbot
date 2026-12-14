package com.amazon.rabbit.android.routingFeedback.models.routing;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.routingFeedback.models.FeedbackQuestionSpecificData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoutingFeedbackContextualData.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0007HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingFeedbackContextualData;", "Lcom/amazon/rabbit/android/routingFeedback/models/FeedbackQuestionSpecificData;", "stop", "Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingFeedbackContextualDataStop;", "driverLocation", "Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingLocation;", "timestampForUserClick", "", "<init>", "(Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingFeedbackContextualDataStop;Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingLocation;Ljava/lang/String;)V", "getStop", "()Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingFeedbackContextualDataStop;", "getDriverLocation", "()Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingLocation;", "setDriverLocation", "(Lcom/amazon/rabbit/android/routingFeedback/models/routing/RoutingLocation;)V", "getTimestampForUserClick", "()Ljava/lang/String;", "setTimestampForUserClick", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitRoutingFeedbackIngress-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RoutingFeedbackContextualData implements FeedbackQuestionSpecificData {
    private RoutingLocation driverLocation;
    private final RoutingFeedbackContextualDataStop stop;
    private String timestampForUserClick;

    public RoutingFeedbackContextualData(RoutingFeedbackContextualDataStop routingFeedbackContextualDataStop, RoutingLocation routingLocation, String str) {
        this.stop = routingFeedbackContextualDataStop;
        this.driverLocation = routingLocation;
        this.timestampForUserClick = str;
    }

    public /* synthetic */ RoutingFeedbackContextualData(RoutingFeedbackContextualDataStop routingFeedbackContextualDataStop, RoutingLocation routingLocation, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(routingFeedbackContextualDataStop, (i2 & 2) != 0 ? null : routingLocation, (i2 & 4) != 0 ? null : str);
    }

    public static /* synthetic */ RoutingFeedbackContextualData copy$default(RoutingFeedbackContextualData routingFeedbackContextualData, RoutingFeedbackContextualDataStop routingFeedbackContextualDataStop, RoutingLocation routingLocation, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            routingFeedbackContextualDataStop = routingFeedbackContextualData.stop;
        }
        if ((i2 & 2) != 0) {
            routingLocation = routingFeedbackContextualData.driverLocation;
        }
        if ((i2 & 4) != 0) {
            str = routingFeedbackContextualData.timestampForUserClick;
        }
        return routingFeedbackContextualData.copy(routingFeedbackContextualDataStop, routingLocation, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RoutingFeedbackContextualDataStop getStop() {
        return this.stop;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoutingLocation getDriverLocation() {
        return this.driverLocation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTimestampForUserClick() {
        return this.timestampForUserClick;
    }

    public final RoutingFeedbackContextualData copy(RoutingFeedbackContextualDataStop stop, RoutingLocation driverLocation, String timestampForUserClick) {
        return new RoutingFeedbackContextualData(stop, driverLocation, timestampForUserClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutingFeedbackContextualData)) {
            return false;
        }
        RoutingFeedbackContextualData routingFeedbackContextualData = (RoutingFeedbackContextualData) other;
        return Intrinsics.areEqual(this.stop, routingFeedbackContextualData.stop) && Intrinsics.areEqual(this.driverLocation, routingFeedbackContextualData.driverLocation) && Intrinsics.areEqual(this.timestampForUserClick, routingFeedbackContextualData.timestampForUserClick);
    }

    @Override // com.amazon.rabbit.android.routingFeedback.models.FeedbackQuestionSpecificData
    public RoutingLocation getDriverLocation() {
        return this.driverLocation;
    }

    public final RoutingFeedbackContextualDataStop getStop() {
        return this.stop;
    }

    @Override // com.amazon.rabbit.android.routingFeedback.models.FeedbackQuestionSpecificData
    public String getTimestampForUserClick() {
        return this.timestampForUserClick;
    }

    public int hashCode() {
        RoutingFeedbackContextualDataStop routingFeedbackContextualDataStop = this.stop;
        int iHashCode = (routingFeedbackContextualDataStop == null ? 0 : routingFeedbackContextualDataStop.hashCode()) * 31;
        RoutingLocation routingLocation = this.driverLocation;
        int iHashCode2 = (iHashCode + (routingLocation == null ? 0 : routingLocation.hashCode())) * 31;
        String str = this.timestampForUserClick;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.amazon.rabbit.android.routingFeedback.models.FeedbackQuestionSpecificData
    public void setDriverLocation(RoutingLocation routingLocation) {
        this.driverLocation = routingLocation;
    }

    @Override // com.amazon.rabbit.android.routingFeedback.models.FeedbackQuestionSpecificData
    public void setTimestampForUserClick(String str) {
        this.timestampForUserClick = str;
    }

    public String toString() {
        RoutingFeedbackContextualDataStop routingFeedbackContextualDataStop = this.stop;
        RoutingLocation routingLocation = this.driverLocation;
        String str = this.timestampForUserClick;
        StringBuilder sb = new StringBuilder("RoutingFeedbackContextualData(stop=");
        sb.append(routingFeedbackContextualDataStop);
        sb.append(", driverLocation=");
        sb.append(routingLocation);
        sb.append(", timestampForUserClick=");
        return G$$ExternalSyntheticOutline0.m(sb, str, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
