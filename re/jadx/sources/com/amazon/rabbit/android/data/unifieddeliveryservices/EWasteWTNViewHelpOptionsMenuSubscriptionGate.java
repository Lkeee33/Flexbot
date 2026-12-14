package com.amazon.rabbit.android.data.unifieddeliveryservices;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWasteWTNViewHelpOptionsMenuSubscriptionGate.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/EWasteWTNViewHelpOptionsMenuSubscriptionGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isEWasteWTNViewHelpOptionsMenuSubscriptionEnabled", "", "()Z", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class EWasteWTNViewHelpOptionsMenuSubscriptionGate {
    public static final int $stable = 8;
    private final WeblabManager weblabManager;

    @Inject
    public EWasteWTNViewHelpOptionsMenuSubscriptionGate(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    public boolean isEWasteWTNViewHelpOptionsMenuSubscriptionEnabled() {
        if (this.weblabManager.isTreatment(Weblab.EWASTE_ANDROID_WTN_VIEW_HELP_OPTIONS_MENU_SUBSCRIPTION, new String[0])) {
            return true;
        }
        RLog.i("EWasteWTNViewHelpOptionsMenuSubscriptionGate", "E-Waste Waste Transfer Note View help options menu subscription is disabled because the weblab is off", (Throwable) null);
        return false;
    }
}
