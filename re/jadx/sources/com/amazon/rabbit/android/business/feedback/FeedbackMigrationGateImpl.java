package com.amazon.rabbit.android.business.feedback;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeedbackMigrationGateImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/business/feedback/FeedbackMigrationGateImpl;", "Lcom/amazon/rabbit/android/business/feedback/FeedbackMigrationGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isEnabled", "", "isBusinessHoursAccessCodeDisabled", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeedbackMigrationGateImpl implements FeedbackMigrationGate {
    private static final String TAG;
    private final WeblabManager weblabManager;
    public static final int $stable = 8;

    static {
        Intrinsics.checkNotNullExpressionValue("FeedbackMigrationGateImpl", "getSimpleName(...)");
        TAG = "FeedbackMigrationGateImpl";
    }

    @Inject
    public FeedbackMigrationGateImpl(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.rabbit.android.business.feedback.FeedbackMigrationGate
    public boolean isBusinessHoursAccessCodeDisabled() {
        try {
            return this.weblabManager.isTreatment(Weblab.RABBIT_ANDROID_FEEDBACK_MIGRATION, "T2");
        } catch (Exception e2) {
            RLog.w(TAG, "Error determining if business hours access code should be disabled", e2);
            return false;
        }
    }

    @Override // com.amazon.rabbit.android.business.feedback.FeedbackMigrationGate
    public boolean isEnabled() {
        try {
            return this.weblabManager.isTreatment(Weblab.RABBIT_ANDROID_FEEDBACK_MIGRATION, "T1");
        } catch (Exception e2) {
            RLog.w(TAG, "Error determining if IAQ migration is enabled", e2);
            return false;
        }
    }
}
