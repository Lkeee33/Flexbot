package com.amazon.rabbit.incidentreport;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.incidentreport.presentation.PhotoFeatureEnabledProvider;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoFeatureEnabledProviderImpl.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/incidentreport/PhotoFeatureEnabledProviderImpl;", "Lcom/amazon/lastmile/incidentreport/presentation/PhotoFeatureEnabledProvider;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;)V", "isEnabled", "", "RabbitIncidentReport-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PhotoFeatureEnabledProviderImpl implements PhotoFeatureEnabledProvider {
    public static final int $stable = 8;
    private final WeblabManager weblabManager;

    public PhotoFeatureEnabledProviderImpl(WeblabManager weblabManager) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        this.weblabManager = weblabManager;
    }

    @Override // com.amazon.lastmile.incidentreport.presentation.PhotoFeatureEnabledProvider
    public boolean isEnabled() {
        return !Intrinsics.areEqual(this.weblabManager.getTreatment(Weblab.RABBIT_ANDROID_INCIDENT_REPORT_PHOTO), "C");
    }
}
