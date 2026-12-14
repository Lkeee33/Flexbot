package com.amazon.rabbit.android.business.surveys;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyIaqMigrationGateImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/business/surveys/SurveyIaqMigrationGateImpl;", "Lcom/amazon/rabbit/android/business/surveys/SurveyIaqMigrationGate;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isEnabled", "", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SurveyIaqMigrationGateImpl implements SurveyIaqMigrationGate {
    private static final String TAG;
    private final WeblabManager weblabManager;
    public static final int $stable = 8;

    static {
        Intrinsics.checkNotNullExpressionValue("SurveyIaqMigrationGateImpl", "getSimpleName(...)");
        TAG = "SurveyIaqMigrationGateImpl";
    }

    @Inject
    public SurveyIaqMigrationGateImpl(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.rabbit.android.business.surveys.SurveyIaqMigrationGate
    public boolean isEnabled() {
        try {
            return this.weblabManager.isTreatment(Weblab.RABBIT_ANDROID_IAQ_MIGRATION, "T1");
        } catch (Exception e2) {
            RLog.w(TAG, "Error determining if IAQ migration is enabled", e2);
            return false;
        }
    }
}
