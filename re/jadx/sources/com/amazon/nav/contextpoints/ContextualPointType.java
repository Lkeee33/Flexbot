package com.amazon.nav.contextpoints;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextualPointType.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/nav/contextpoints/ContextualPointType;", "", "<init>", "()V", "TrafficLight", "StopSign", "RailroadGate", "Lcom/amazon/nav/contextpoints/ContextualPointType$RailroadGate;", "Lcom/amazon/nav/contextpoints/ContextualPointType$StopSign;", "Lcom/amazon/nav/contextpoints/ContextualPointType$TrafficLight;", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ContextualPointType {

    /* JADX INFO: compiled from: ContextualPointType.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/nav/contextpoints/ContextualPointType$RailroadGate;", "Lcom/amazon/nav/contextpoints/ContextualPointType;", "<init>", "()V", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RailroadGate extends ContextualPointType {
        public static final RailroadGate INSTANCE = new RailroadGate();

        private RailroadGate() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ContextualPointType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/nav/contextpoints/ContextualPointType$StopSign;", "Lcom/amazon/nav/contextpoints/ContextualPointType;", "subType", "Lcom/amazon/nav/contextpoints/StopSignSubType;", "<init>", "(Lcom/amazon/nav/contextpoints/StopSignSubType;)V", "getSubType", "()Lcom/amazon/nav/contextpoints/StopSignSubType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class StopSign extends ContextualPointType {
        private final StopSignSubType subType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StopSign(StopSignSubType subType) {
            super(null);
            Intrinsics.checkNotNullParameter(subType, "subType");
            this.subType = subType;
        }

        public static /* synthetic */ StopSign copy$default(StopSign stopSign, StopSignSubType stopSignSubType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                stopSignSubType = stopSign.subType;
            }
            return stopSign.copy(stopSignSubType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final StopSignSubType getSubType() {
            return this.subType;
        }

        public final StopSign copy(StopSignSubType subType) {
            Intrinsics.checkNotNullParameter(subType, "subType");
            return new StopSign(subType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StopSign) && this.subType == ((StopSign) other).subType;
        }

        public final StopSignSubType getSubType() {
            return this.subType;
        }

        public int hashCode() {
            return this.subType.hashCode();
        }

        public String toString() {
            return "StopSign(subType=" + this.subType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: ContextualPointType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/nav/contextpoints/ContextualPointType$TrafficLight;", "Lcom/amazon/nav/contextpoints/ContextualPointType;", "subType", "Lcom/amazon/nav/contextpoints/TrafficLightSubType;", "<init>", "(Lcom/amazon/nav/contextpoints/TrafficLightSubType;)V", "getSubType", "()Lcom/amazon/nav/contextpoints/TrafficLightSubType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "NavigationAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class TrafficLight extends ContextualPointType {
        private final TrafficLightSubType subType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TrafficLight(TrafficLightSubType subType) {
            super(null);
            Intrinsics.checkNotNullParameter(subType, "subType");
            this.subType = subType;
        }

        public static /* synthetic */ TrafficLight copy$default(TrafficLight trafficLight, TrafficLightSubType trafficLightSubType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                trafficLightSubType = trafficLight.subType;
            }
            return trafficLight.copy(trafficLightSubType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TrafficLightSubType getSubType() {
            return this.subType;
        }

        public final TrafficLight copy(TrafficLightSubType subType) {
            Intrinsics.checkNotNullParameter(subType, "subType");
            return new TrafficLight(subType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrafficLight) && this.subType == ((TrafficLight) other).subType;
        }

        public final TrafficLightSubType getSubType() {
            return this.subType;
        }

        public int hashCode() {
            return this.subType.hashCode();
        }

        public String toString() {
            return "TrafficLight(subType=" + this.subType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ContextualPointType() {
    }

    public /* synthetic */ ContextualPointType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
