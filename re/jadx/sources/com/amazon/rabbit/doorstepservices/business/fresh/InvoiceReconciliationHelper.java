package com.amazon.rabbit.doorstepservices.business.fresh;

import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.data.stops.model.StopHelper;
import com.amazon.rabbit.android.presentation.reason.ReturnMenuReason;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvoiceReconciliationHelper.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/business/fresh/InvoiceReconciliationHelper;", "", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "isInvoiceReconEnabled", "", "isWayfindingExperienceEnabled", "stop", "Lcom/amazon/rabbit/android/data/stops/model/Stop;", "findReasonCodeByIndex", "Lcom/amazon/rabbit/android/presentation/reason/ReturnMenuReason;", "index", "", "(Ljava/lang/Integer;)Lcom/amazon/rabbit/android/presentation/reason/ReturnMenuReason;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class InvoiceReconciliationHelper {
    private final RemoteConfigFacade remoteConfigFacade;

    @Inject
    public InvoiceReconciliationHelper(RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.remoteConfigFacade = remoteConfigFacade;
    }

    public ReturnMenuReason findReasonCodeByIndex(Integer index) {
        if (index != null && index.intValue() == 1) {
            return ReturnMenuReason.ITEM_DAMAGED;
        }
        if (index != null && index.intValue() == 2) {
            return ReturnMenuReason.ITEM_MISSING;
        }
        if (index != null && index.intValue() == 3) {
            return ReturnMenuReason.ITEM_INCORRECT;
        }
        if (index != null && index.intValue() == 4) {
            return ReturnMenuReason.ITEM_NO_LONGER_WANTED;
        }
        return null;
    }

    public final boolean isInvoiceReconEnabled() {
        return this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.FRESH_INVOICE_RECONCILIATION);
    }

    public final boolean isWayfindingExperienceEnabled(Stop stop) {
        Intrinsics.checkNotNullParameter(stop, "stop");
        return isInvoiceReconEnabled() && StopHelper.isINFreshDelivery(stop);
    }
}
