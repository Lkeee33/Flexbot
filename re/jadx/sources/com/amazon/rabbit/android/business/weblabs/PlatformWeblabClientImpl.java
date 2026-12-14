package com.amazon.rabbit.android.business.weblabs;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.lmp.earnings.presentation.common.model.config.constants.TenantSpecificationWidgetConstants;
import com.amazon.rabbit.platform.weblab.PlatformWeblabClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformWeblabClientImpl.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/business/weblabs/PlatformWeblabClientImpl;", "Lcom/amazon/rabbit/platform/weblab/PlatformWeblabClient;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isWeblabInTreatment", "", "weblabName", "", TenantSpecificationWidgetConstants.ADDITIONAL_LOOKUP_KEY_TREATMENT, "isWeblabEnabled", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlatformWeblabClientImpl implements PlatformWeblabClient {
    public static final int $stable = 8;
    private final WeblabManager weblabManager;

    public PlatformWeblabClientImpl(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.rabbit.platform.weblab.PlatformWeblabClient
    public boolean isWeblabEnabled(String weblabName) {
        Intrinsics.checkNotNullParameter(weblabName, "weblabName");
        return this.weblabManager.isTreatment(Weblab.valueOf(weblabName), new String[0]);
    }

    @Override // com.amazon.rabbit.platform.weblab.PlatformWeblabClient
    public boolean isWeblabInTreatment(String weblabName, String treatment) {
        Intrinsics.checkNotNullParameter(weblabName, "weblabName");
        Intrinsics.checkNotNullParameter(treatment, "treatment");
        return this.weblabManager.isTreatment(Weblab.valueOf(weblabName), treatment);
    }
}
