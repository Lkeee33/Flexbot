package com.amazon.geo.routingv2.metrics;

import com.amazon.geo.client.navigation.MessageBusErrorType;
import com.amazon.geo.client.navigation.TransporterActivityConflationStatus;
import com.amazon.geo.client.navigation.TransporterActivityTransitionType;
import com.amazon.majixplatform.metrics.ModeOfTransportConflationStatus;
import com.amazon.majixplatform.metrics.ModeOfTransportTransitionType;
import com.amazon.majixplatform.metrics.RoutingState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricsConversions.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0000\u001a\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0000¨\u0006\f"}, d2 = {"toMetricsRoutingState", "Lcom/amazon/majixplatform/metrics/RoutingState;", "Lcom/amazon/geo/client/navigation/RoutingState;", "toMetricsConflationStatus", "Lcom/amazon/majixplatform/metrics/ModeOfTransportConflationStatus;", "Lcom/amazon/geo/client/navigation/TransporterActivityConflationStatus;", "toMetricsTransitionType", "Lcom/amazon/majixplatform/metrics/ModeOfTransportTransitionType;", "Lcom/amazon/geo/client/navigation/TransporterActivityTransitionType;", "toMetricsMessageBusErrorType", "Lcom/amazon/majixplatform/metrics/MessageBusErrorType;", "Lcom/amazon/geo/client/navigation/MessageBusErrorType;", "GranTorino_ProdRelease"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MetricsConversionsKt {

    /* JADX INFO: compiled from: MetricsConversions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[TransporterActivityConflationStatus.values().length];
            try {
                iArr[TransporterActivityConflationStatus.UNCHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransporterActivityConflationStatus.UPGRADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransporterActivityConflationStatus.DOWNGRADED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TransporterActivityTransitionType.values().length];
            try {
                iArr2[TransporterActivityTransitionType.IGNORED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TransporterActivityTransitionType.CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TransporterActivityTransitionType.ADJUSTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[MessageBusErrorType.values().length];
            try {
                iArr3[MessageBusErrorType.NO_ADAPTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[MessageBusErrorType.INVALID_CONFIGURATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[MessageBusErrorType.SERVICE_UNAVAILABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[MessageBusErrorType.SEND_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[MessageBusErrorType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public static final ModeOfTransportConflationStatus toMetricsConflationStatus(TransporterActivityConflationStatus transporterActivityConflationStatus) {
        Intrinsics.checkNotNullParameter(transporterActivityConflationStatus, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[transporterActivityConflationStatus.ordinal()];
        if (i2 == 1) {
            return ModeOfTransportConflationStatus.UNCHANGED;
        }
        if (i2 == 2) {
            return ModeOfTransportConflationStatus.UPGRADED;
        }
        if (i2 == 3) {
            return ModeOfTransportConflationStatus.DOWNGRADED;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final com.amazon.majixplatform.metrics.MessageBusErrorType toMetricsMessageBusErrorType(MessageBusErrorType messageBusErrorType) {
        Intrinsics.checkNotNullParameter(messageBusErrorType, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$2[messageBusErrorType.ordinal()];
        if (i2 == 1) {
            return com.amazon.majixplatform.metrics.MessageBusErrorType.NO_ADAPTER;
        }
        if (i2 == 2) {
            return com.amazon.majixplatform.metrics.MessageBusErrorType.INVALID_CONFIGURATION;
        }
        if (i2 == 3) {
            return com.amazon.majixplatform.metrics.MessageBusErrorType.SERVICE_UNAVAILABLE;
        }
        if (i2 == 4) {
            return com.amazon.majixplatform.metrics.MessageBusErrorType.SEND_FAILED;
        }
        if (i2 == 5) {
            return com.amazon.majixplatform.metrics.MessageBusErrorType.UNKNOWN;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final RoutingState toMetricsRoutingState(com.amazon.geo.client.navigation.RoutingState routingState) {
        Intrinsics.checkNotNullParameter(routingState, "<this>");
        String tripId = routingState.getTripId();
        Intrinsics.checkNotNullExpressionValue(tripId, "getTripId(...)");
        String requestId = routingState.getRequestId();
        Intrinsics.checkNotNullExpressionValue(requestId, "getRequestId(...)");
        String responseId = routingState.getResponseId();
        Intrinsics.checkNotNullExpressionValue(responseId, "getResponseId(...)");
        return new RoutingState(tripId, requestId, responseId, routingState.getCurrentSegmentId(), routingState.getIsUsingProvidedOriginSegment(), routingState.getApiSource(), routingState.getWayfindingMode(), routingState.getAddressId());
    }

    public static final ModeOfTransportTransitionType toMetricsTransitionType(TransporterActivityTransitionType transporterActivityTransitionType) {
        Intrinsics.checkNotNullParameter(transporterActivityTransitionType, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$1[transporterActivityTransitionType.ordinal()];
        if (i2 == 1) {
            return ModeOfTransportTransitionType.IGNORED;
        }
        if (i2 == 2) {
            return ModeOfTransportTransitionType.CHANGED;
        }
        if (i2 == 3) {
            return ModeOfTransportTransitionType.ADJUSTED;
        }
        throw new NoWhenBranchMatchedException();
    }
}
