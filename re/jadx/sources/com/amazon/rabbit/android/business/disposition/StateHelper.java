package com.amazon.rabbit.android.business.disposition;

import a.F$$ExternalSyntheticOutline2;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.mobile.logging.Logger;
import com.amazon.lastmile.mobile.logging.Severity;
import com.amazon.rabbit.android.data.scancompliance.model.CallStatus;
import com.amazon.rabbit.android.onroad.core.data.disposition.BaseDispositionOption;
import com.amazon.rabbit.android.onroad.data.disposition.OptionState;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import defpackage.MetricSchema$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StateHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010\u0011J\"\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\u0018\u001a\u00020\u00172\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/business/disposition/StateHelper;", "", "<init>", "()V", "logger", "Lcom/amazon/lastmile/mobile/logging/Logger;", "getState", "Lcom/amazon/rabbit/android/onroad/data/disposition/OptionState;", "option", "Lcom/amazon/rabbit/android/onroad/core/data/disposition/BaseDispositionOption;", "callStatus", "Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;", "callDuration", "", "(Lcom/amazon/rabbit/android/onroad/core/data/disposition/BaseDispositionOption;Lcom/amazon/rabbit/android/data/scancompliance/model/CallStatus;Ljava/lang/Long;)Lcom/amazon/rabbit/android/onroad/data/disposition/OptionState;", "checkExtendedDurationForReasonCodes", "reasonCode", "(Ljava/lang/Object;Ljava/lang/Long;)Lcom/amazon/rabbit/android/onroad/data/disposition/OptionState;", "minCallDurationInSeconds", "isAddressNotFound", "", "isCustomerUnavailable", "baseDispositionOptionToPrint", "", "callStatusToPrint", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class StateHelper {
    private static final String REASON_CODE_ADDRESS_NOT_FOUND = "ADDRESS_NOT_FOUND";
    private static final String REASON_CODE_CUSTOMER_UNAVAILABLE = "CUSTOMER_UNAVAILABLE";
    private final Logger logger;
    public static final int $stable = 8;

    @Inject
    public StateHelper() {
        Logger.Companion companion = Logger.INSTANCE;
        this.logger = new Logger(MetricSchema$$ExternalSyntheticOutline0.m(StateHelper.class), Severity.Verbose, null, 4, null);
    }

    private final String baseDispositionOptionToPrint(BaseDispositionOption option) {
        if (option == null) {
            return "null";
        }
        List<String> list = option.reasonCodeInstructions;
        return "reasonCode: " + option.reasonCode + ", reasonCodeInstructions: " + list;
    }

    private final String callStatusToPrint(CallStatus callStatus) {
        return callStatus == null ? "null" : callStatus.toString();
    }

    private final OptionState checkExtendedDurationForReasonCodes(Object reasonCode, long callDuration, long minCallDurationInSeconds) {
        if (callDuration >= minCallDurationInSeconds) {
            Logger logger = this.logger;
            String tag = logger.getTag();
            Severity severity = Severity.Info;
            if (logger.getMinSeverity().compareTo(severity) <= 0) {
                StringBuilder sb = new StringBuilder("Feature gate enabled: ");
                sb.append(reasonCode);
                sb.append(" requires ");
                sb.append(minCallDurationInSeconds);
                logger.write(severity, null, tag, F$$ExternalSyntheticOutline2.m(callDuration, "s, duration was ", "s - ENABLED", sb));
            }
            return OptionState.ENABLE;
        }
        Logger logger2 = this.logger;
        String tag2 = logger2.getTag();
        Severity severity2 = Severity.Info;
        if (logger2.getMinSeverity().compareTo(severity2) <= 0) {
            StringBuilder sb2 = new StringBuilder("Feature gate enabled: ");
            sb2.append(reasonCode);
            sb2.append(" requires ");
            sb2.append(minCallDurationInSeconds);
            logger2.write(severity2, null, tag2, F$$ExternalSyntheticOutline2.m(callDuration, "s, duration was ", "s - ENABLE_SHOW_C2C_POPUP", sb2));
        }
        return OptionState.ENABLE_SHOW_C2C_POPUP;
    }

    private final OptionState checkExtendedDurationForReasonCodes(Object reasonCode, Long callDuration) {
        Logger logger = this.logger;
        String tag = logger.getTag();
        Severity severity = Severity.Info;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            logger.write(severity, null, tag, "checkExtendedDurationForReasonCodes " + callDuration + " = " + callDuration + ", reasonCode = " + reasonCode);
        }
        return ((isAddressNotFound(reasonCode) || isCustomerUnavailable(reasonCode)) && callDuration != null) ? checkExtendedDurationForReasonCodes(reasonCode, callDuration.longValue(), 10L) : OptionState.ENABLE;
    }

    public static /* synthetic */ OptionState getState$default(StateHelper stateHelper, BaseDispositionOption baseDispositionOption, CallStatus callStatus, Long l2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            l2 = null;
        }
        return stateHelper.getState(baseDispositionOption, callStatus, l2);
    }

    private final boolean isAddressNotFound(Object reasonCode) {
        return Intrinsics.areEqual(reasonCode != null ? reasonCode.toString() : null, "ADDRESS_NOT_FOUND") || reasonCode == TransportObjectReason.ADDRESS_NOT_FOUND;
    }

    private final boolean isCustomerUnavailable(Object reasonCode) {
        return Intrinsics.areEqual(reasonCode != null ? reasonCode.toString() : null, "CUSTOMER_UNAVAILABLE") || reasonCode == TransportObjectReason.CUSTOMER_UNAVAILABLE;
    }

    public final OptionState getState(BaseDispositionOption option, CallStatus callStatus, Long callDuration) {
        Intrinsics.checkNotNullParameter(option, "option");
        Logger logger = this.logger;
        String tag = logger.getTag();
        Severity severity = Severity.Info;
        if (logger.getMinSeverity().compareTo(severity) <= 0) {
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("get state: ", baseDispositionOptionToPrint(option), ", ", callStatusToPrint(callStatus), ", duration: ");
            sbM.append(callDuration);
            logger.write(severity, null, tag, sbM.toString());
        }
        List<String> list = option.reasonCodeInstructions;
        if (list == null || list.isEmpty()) {
            return OptionState.ENABLE;
        }
        if (!list.contains("REQUIRE_CALL_CUSTOMER_ATTEMPTED") && !list.contains("REQUIRE_CALL_CUSTOMER_SUCCESSFUL")) {
            return OptionState.ENABLE;
        }
        if (callStatus == null || callStatus == CallStatus.UNKNOWN) {
            return OptionState.ENABLE;
        }
        if (callStatus == CallStatus.UNSUCCESSFUL || callStatus == CallStatus.EXCEPTION) {
            return OptionState.ENABLE_SHOW_C2C_POPUP;
        }
        if (list.contains("REQUIRE_CALL_CUSTOMER_ATTEMPTED") && callStatus == CallStatus.ATTEMPTED) {
            return OptionState.ENABLE;
        }
        return (list.contains("REQUIRE_CALL_CUSTOMER_SUCCESSFUL") && callStatus == CallStatus.SUCCESSFUL) ? checkExtendedDurationForReasonCodes(option.reasonCode, callDuration) : OptionState.DISABLE;
    }
}
