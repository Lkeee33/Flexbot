package com.amazon.rabbit.androidPokedexLibrary.statemachine;

import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.behaviors.TransporterBehaviorStore;
import com.amazon.rabbit.android.data.behaviors.model.LearningPortalBehavior;
import com.amazon.rabbit.android.data.behaviors.model.RabbitLearningPortalBehavior;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import com.amazon.rabbit.android.data.transporter.TransporterAttributeStore;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.transportercommon.model.CompanyType;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalStateManager.kt */
/* JADX INFO: loaded from: classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\b\u0010\u000f\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/LearningPortalStateManager;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfig", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "transporterAttributeStore", "Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;", "transporterBehaviorStore", "Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorStore;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorStore;)V", "isLearningPortalEnabled", "", "isOnboardingLearningPortalEnabled", "isFeatureEnabled", "isWeblabEnabled", "isLearningPortalTASBehaviorEnabled", "AndroidPokedexLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LearningPortalStateManager {
    private final RemoteConfigFacade remoteConfig;
    private final TransporterAttributeStore transporterAttributeStore;
    private final TransporterBehaviorStore transporterBehaviorStore;
    private final WeblabManager weblabManager;

    /* JADX INFO: compiled from: LearningPortalStateManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CompanyType.values().length];
            try {
                iArr[CompanyType.DSP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CompanyType.IHS_STORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public LearningPortalStateManager(WeblabManager weblabManager, RemoteConfigFacade remoteConfig, TransporterAttributeStore transporterAttributeStore, TransporterBehaviorStore transporterBehaviorStore) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(transporterAttributeStore, "transporterAttributeStore");
        Intrinsics.checkNotNullParameter(transporterBehaviorStore, "transporterBehaviorStore");
        this.weblabManager = weblabManager;
        this.remoteConfig = remoteConfig;
        this.transporterAttributeStore = transporterAttributeStore;
        this.transporterBehaviorStore = transporterBehaviorStore;
    }

    private final boolean isFeatureEnabled() {
        return this.remoteConfig.isFeatureEnabled(RemoteFeature.LEARNING_PORTAL);
    }

    private final boolean isLearningPortalTASBehaviorEnabled() {
        try {
            return ((RabbitLearningPortalBehavior) this.transporterBehaviorStore.getBehaviorValue(new LearningPortalBehavior())) == RabbitLearningPortalBehavior.Enabled;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean isWeblabEnabled() {
        if (this.transporterAttributeStore.isDP()) {
            return this.weblabManager.isTreatment(Weblab.RABBIT_LEARNING_PORTAL_DP, "T1");
        }
        CompanyType transporterType = this.transporterAttributeStore.getTransporterType();
        int i2 = transporterType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[transporterType.ordinal()];
        if (i2 != 1 && i2 != 2) {
            RLog.w("LearningPortalStateManager", this.transporterAttributeStore.getTransporterType() + " is not supported", (Throwable) null);
            return false;
        }
        return this.weblabManager.isTreatment(Weblab.RABBIT_LEARNING_PORTAL_DA, "T1");
    }

    public final boolean isLearningPortalEnabled() {
        return isFeatureEnabled() && isWeblabEnabled() && isLearningPortalTASBehaviorEnabled();
    }

    public final boolean isOnboardingLearningPortalEnabled() {
        return isWeblabEnabled() && this.weblabManager.isTreatment(Weblab.RABBIT_LEARNING_PORTAL_FOR_ONBOARDING, "T1") && isLearningPortalTASBehaviorEnabled();
    }
}
