package com.amazon.geo.routingv2.elcamino;

import com.amazon.nav.triprequest.TripRequestException;
import com.amazon.rabbit.android.payment.ezetap.EzetapConstants;
import com.ezetap.sdk.AppConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ECErrorCodeMapping.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/geo/routingv2/elcamino/ECErrorCodeMapping;", "", "<init>", "()V", "errorCodeMap", "", "", "Lcom/amazon/nav/triprequest/TripRequestException$FailureReason;", "getFailureReasonFromErrorCode", EzetapConstants.CODE, "GranTorino_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ECErrorCodeMapping {
    public static final ECErrorCodeMapping INSTANCE = new ECErrorCodeMapping();
    private static Map<Integer, TripRequestException.FailureReason> errorCodeMap;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        errorCodeMap = linkedHashMap;
        TripRequestException.FailureReason failureReason = TripRequestException.FailureReason.EXTERNAL_SERVICE_ISSUE;
        linkedHashMap.put(503, failureReason);
        errorCodeMap.put(2350, failureReason);
        errorCodeMap.put(3001, TripRequestException.FailureReason.PT_TIME_CONSTRAINT);
        errorCodeMap.put(3002, TripRequestException.FailureReason.BAD_DESTINATION);
        errorCodeMap.put(3003, TripRequestException.FailureReason.BAD_ORIGIN);
        Map<Integer, TripRequestException.FailureReason> map = errorCodeMap;
        TripRequestException.FailureReason failureReason2 = TripRequestException.FailureReason.CANNOT_ROUTE;
        map.put(3004, failureReason2);
        errorCodeMap.put(Integer.valueOf(AppConstants.REQ_CODE_UPDATE_BALANCE), failureReason2);
        errorCodeMap.put(Integer.valueOf(AppConstants.REQ_CODE_RESET_PWD), TripRequestException.FailureReason.START_EQUALS_END);
        errorCodeMap.put(Integer.valueOf(AppConstants.REQ_CODE_SERVICE_REQUEST), TripRequestException.FailureReason.NETWORK_CONNECTIVITY);
        errorCodeMap.put(Integer.valueOf(AppConstants.REQ_CODE_UPDATE_SETTING), failureReason);
    }

    private ECErrorCodeMapping() {
    }

    public final TripRequestException.FailureReason getFailureReasonFromErrorCode(int code) {
        if (!errorCodeMap.containsKey(Integer.valueOf(code))) {
            return TripRequestException.FailureReason.ROUTE_NOT_FOUND;
        }
        TripRequestException.FailureReason failureReason = errorCodeMap.get(Integer.valueOf(code));
        Intrinsics.checkNotNull(failureReason);
        return failureReason;
    }
}
