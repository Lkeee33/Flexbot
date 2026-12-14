package com.amazon.rabbit.android.util;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.ptrs.model.TransportRequest;
import com.amazon.rabbit.android.log.RLog;
import io.ktor.utils.io.charsets.UTFKt$$ExternalSyntheticOutline0;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanComplianceUtil.kt */
/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred(parameters = 1)
@Singleton
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/util/ScanComplianceUtil;", "", "<init>", "()V", "isScanComplianceTelephonySolution", "", "transportRequestList", "", "Lcom/amazon/rabbit/android/data/ptrs/model/TransportRequest;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class ScanComplianceUtil {
    public static final int $stable = 0;

    @Inject
    public ScanComplianceUtil() {
    }

    public boolean isScanComplianceTelephonySolution(List<TransportRequest> transportRequestList) {
        Intrinsics.checkNotNullParameter(transportRequestList, "transportRequestList");
        RLog.i("ScanComplianceUtil", "checking if telephony feature enabled", (Throwable) null);
        for (TransportRequest transportRequest : transportRequestList) {
            if (transportRequest.getTelephonyEnabled() == null || Intrinsics.areEqual(transportRequest.getTelephonyEnabled(), Boolean.TRUE)) {
                UTFKt$$ExternalSyntheticOutline0.m("telephony enabled for scannable id: ", transportRequest.getScannableId(), "ScanComplianceUtil", (Throwable) null);
                return true;
            }
        }
        RLog.i("ScanComplianceUtil", "telephony feature is disabled", (Throwable) null);
        return false;
    }
}
