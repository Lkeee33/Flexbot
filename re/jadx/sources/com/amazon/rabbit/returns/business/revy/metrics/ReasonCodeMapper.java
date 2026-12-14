package com.amazon.rabbit.returns.business.revy.metrics;

import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import java.net.SocketTimeoutException;
import java.util.Set;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReasonCodeMapper.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/returns/business/revy/metrics/ReasonCodeMapper;", "", "<init>", "()V", ReasonCodeMapper.ADOL_CLOSED, "", ReasonCodeMapper.COUNTER_REJECTED, "ADDRESS_NOT_FOUND", "NETWORK_FAILURE", "TIMEOUT", ReasonCodeMapper.LOCATION_NO_LONGER_AVAILABLE, "OTHER", "UNKNOWN", "DOCUMENTED_REASON_CODES", "", "getDOCUMENTED_REASON_CODES", "()Ljava/util/Set;", "HTTP_REQUEST_TIMEOUT", "", "HTTP_CONFLICT", "HTTP_GATEWAY_TIMEOUT", "fromTransportObjectReason", "reason", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "fromSelectionFailure", WeightUnit.TONS, "", "isTimeout", "", "fromGatewayException", "e", "Lcom/amazon/rabbit/android/data/gateway/GatewayException;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReasonCodeMapper {
    public static final String ADDRESS_NOT_FOUND = "ADDRESS_NOT_FOUND";
    private static final int HTTP_CONFLICT = 409;
    private static final int HTTP_GATEWAY_TIMEOUT = 504;
    private static final int HTTP_REQUEST_TIMEOUT = 408;
    public static final String NETWORK_FAILURE = "NETWORK_FAILURE";
    public static final String OTHER = "OTHER";
    public static final String TIMEOUT = "TIMEOUT";
    public static final String UNKNOWN = "UNKNOWN";
    public static final ReasonCodeMapper INSTANCE = new ReasonCodeMapper();
    public static final String ADOL_CLOSED = "ADOL_CLOSED";
    public static final String COUNTER_REJECTED = "COUNTER_REJECTED";
    public static final String LOCATION_NO_LONGER_AVAILABLE = "LOCATION_NO_LONGER_AVAILABLE";
    private static final Set<String> DOCUMENTED_REASON_CODES = SetsKt__SetsKt.setOf((Object[]) new String[]{ADOL_CLOSED, COUNTER_REJECTED, "ADDRESS_NOT_FOUND", "NETWORK_FAILURE", "TIMEOUT", LOCATION_NO_LONGER_AVAILABLE, "OTHER", "UNKNOWN"});

    /* JADX INFO: compiled from: ReasonCodeMapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TransportObjectReason.values().length];
            try {
                iArr[TransportObjectReason.ADOL_BUSINESS_CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransportObjectReason.BUSINESS_CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TransportObjectReason.ADOL_REJECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TransportObjectReason.ADOL_ADDRESS_NOT_FOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TransportObjectReason.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ReasonCodeMapper() {
    }

    private final String fromGatewayException(GatewayException e2) {
        Integer numErrorCode = e2.errorCode();
        if (numErrorCode != null && numErrorCode.intValue() == 409) {
            return LOCATION_NO_LONGER_AVAILABLE;
        }
        if (numErrorCode != null && numErrorCode.intValue() == HTTP_REQUEST_TIMEOUT) {
            return "TIMEOUT";
        }
        return (numErrorCode != null && numErrorCode.intValue() == 504) ? "TIMEOUT" : "OTHER";
    }

    private final boolean isTimeout(Throwable t2) {
        return (t2 instanceof SocketTimeoutException) || (t2 instanceof TimeoutException);
    }

    public final String fromSelectionFailure(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        if (t2 instanceof NetworkFailureException) {
            return "NETWORK_FAILURE";
        }
        if (isTimeout(t2)) {
            return "TIMEOUT";
        }
        return t2 instanceof GatewayException ? fromGatewayException((GatewayException) t2) : "OTHER";
    }

    public final String fromTransportObjectReason(TransportObjectReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        int i2 = WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return ADOL_CLOSED;
        }
        if (i2 == 3) {
            return COUNTER_REJECTED;
        }
        if (i2 != 4) {
            return i2 != 5 ? "UNKNOWN" : "OTHER";
        }
        return "ADDRESS_NOT_FOUND";
    }

    public final Set<String> getDOCUMENTED_REASON_CODES() {
        return DOCUMENTED_REASON_CODES;
    }
}
