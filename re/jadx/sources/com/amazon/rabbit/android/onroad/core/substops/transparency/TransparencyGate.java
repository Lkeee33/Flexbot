package com.amazon.rabbit.android.onroad.core.substops.transparency;

import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabId;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransparencyGate.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\u000b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\f\u001a\u00020\t8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\f\u0010\nR\u0011\u0010\u000f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/substops/transparency/TransparencyGate;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;)V", "isGroupStopPinsOnMapEnabled", "", "()Z", "isGroupStopLocationsDisplayEnabled", "isGroupStopLocationsAndPinsDisplayEnabled", "isGroupStopLocationsAndPinsDisplayEnabled$annotations", "()V", "isMultiLocationTerminologyEnabled", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class TransparencyGate {
    private final RemoteConfigFacade remoteConfigFacade;
    private final WeblabManager weblabManager;

    @Inject
    public TransparencyGate(WeblabManager weblabManager, RemoteConfigFacade remoteConfigFacade) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        this.weblabManager = weblabManager;
        this.remoteConfigFacade = remoteConfigFacade;
    }

    @VisibleForTesting
    public static /* synthetic */ void isGroupStopLocationsAndPinsDisplayEnabled$annotations() {
    }

    public final boolean isGroupStopLocationsAndPinsDisplayEnabled() {
        WeblabManager weblabManager = this.weblabManager;
        Weblab weblab = Weblab.RABBIT_ANDROID_TRANSPARENCY;
        return (weblabManager.isTreatment(weblab, "T3") && this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.TRANSPARENCY_PILOT)) || this.weblabManager.isTreatment(weblab, WeblabId.TREATMENT_SIXTH_VARIATION);
    }

    public final boolean isGroupStopLocationsDisplayEnabled() {
        if (isGroupStopLocationsAndPinsDisplayEnabled()) {
            return true;
        }
        WeblabManager weblabManager = this.weblabManager;
        Weblab weblab = Weblab.RABBIT_ANDROID_TRANSPARENCY;
        return (weblabManager.isTreatment(weblab, "T2") && this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.TRANSPARENCY_PILOT)) || this.weblabManager.isTreatment(weblab, "T5");
    }

    public final boolean isGroupStopPinsOnMapEnabled() {
        if (isGroupStopLocationsAndPinsDisplayEnabled()) {
            return true;
        }
        WeblabManager weblabManager = this.weblabManager;
        Weblab weblab = Weblab.RABBIT_ANDROID_TRANSPARENCY;
        return (weblabManager.isTreatment(weblab, "T1") && this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.TRANSPARENCY_PILOT)) || this.weblabManager.isTreatment(weblab, "T4");
    }

    public final boolean isMultiLocationTerminologyEnabled() {
        return this.weblabManager.isTreatment(Weblab.MULTI_LOCATION_TERMINOLOGY, "T1");
    }
}
