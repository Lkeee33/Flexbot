package com.amazon.rabbit.android.stopdetail.weblab;

import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.stopdetail.HostScreenTag;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetailDrawerLoadRetryGate.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/android/stopdetail/weblab/DetailDrawerLoadRetryGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "shouldSelfHealLoad", "", "hostScreenTag", "", "isLhyScan", "isTreatment", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "LastHundredYardsStopDetailAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DetailDrawerLoadRetryGate {
    private final WeblabManager weblabManager;

    @Inject
    public DetailDrawerLoadRetryGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    private final boolean isLhyScan(String hostScreenTag) {
        return Intrinsics.areEqual(hostScreenTag, HostScreenTag.LHY_SCAN_PACKAGES.getTag());
    }

    private final boolean isTreatment(String treatment) {
        return this.weblabManager.isTreatment(StopDetailWeblabs.MACHINA_DD_LOAD_RETRY, treatment);
    }

    public final boolean shouldSelfHealLoad(String hostScreenTag) {
        Intrinsics.checkNotNullParameter(hostScreenTag, "hostScreenTag");
        if (isTreatment("T2")) {
            return true;
        }
        return isLhyScan(hostScreenTag) && isTreatment("T1");
    }
}
