package com.amazon.rabbit.android.lasthundredyards.business.delivery;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DoorstepInteractionsGate.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u0011\u0010\t\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/business/delivery/DoorstepInteractionsGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "shouldBlockNameCollection", "", "()Z", "shouldBlockReasonCodeSignatureCollection", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DoorstepInteractionsGate {
    private final WeblabManager weblabManager;

    @Inject
    public DoorstepInteractionsGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    public final boolean shouldBlockNameCollection() {
        String treatment = this.weblabManager.getTreatment(Weblab.BLOCK_DISCRETIONARY_INTERACTION);
        if (Intrinsics.areEqual(treatment, "C")) {
            return this.weblabManager.isTreatment(Weblab.BLOCK_REASON_CODE_INTERACTION, new String[0]);
        }
        return Intrinsics.areEqual(treatment, "T2");
    }

    public final boolean shouldBlockReasonCodeSignatureCollection() {
        String treatment = this.weblabManager.getTreatment(Weblab.BLOCK_DISCRETIONARY_INTERACTION);
        int iHashCode = treatment.hashCode();
        if (iHashCode != 67) {
            if (iHashCode != 2653) {
                if (iHashCode == 2654 && treatment.equals("T2")) {
                    return true;
                }
            } else if (treatment.equals("T1")) {
                return true;
            }
        } else if (treatment.equals("C")) {
            return this.weblabManager.isTreatment(Weblab.BLOCK_REASON_CODE_INTERACTION, new String[0]);
        }
        return false;
    }
}
