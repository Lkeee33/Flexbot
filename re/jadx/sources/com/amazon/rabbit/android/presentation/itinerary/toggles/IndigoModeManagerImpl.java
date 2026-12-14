package com.amazon.rabbit.android.presentation.itinerary.toggles;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.model.SessionWrapper;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import com.amazon.rabbit.android.data.transporter.TransporterAttributeStore;
import com.amazon.rabbit.android.data.transporter.TransporterSessionHelper;
import com.amazon.rabbit.android.pioneer.api.PioneerRemoteConfig;
import com.amazon.rabbit.android.pioneer.api.PioneerWeblab;
import com.amazon.rabbit.android.presentation.core.IndigoWeblabs;
import com.amazon.rabbit.android.presentation.workhour.WorkHourSession;
import com.amazon.rabbit.android.shared.itinerary.IndigoModeManager;
import com.amazon.transporterattributeservice.OperationalStatus;
import com.google.common.base.Optional;
import dagger.Lazy;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IndigoModeManagerImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\r\u0010\u0012\u001a\u00070\u0010¢\u0006\u0002\b\u0013H\u0016J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itinerary/toggles/IndigoModeManagerImpl;", "Lcom/amazon/rabbit/android/shared/itinerary/IndigoModeManager;", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfigFacade", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "transporterAttributeStore", "Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;", "workHourSession", "Ldagger/Lazy;", "Lcom/amazon/rabbit/android/presentation/workhour/WorkHourSession;", "mTransporterSessionHelper", "Lcom/amazon/rabbit/android/data/transporter/TransporterSessionHelper;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;Lcom/amazon/rabbit/android/data/transporter/TransporterAttributeStore;Ldagger/Lazy;Ldagger/Lazy;)V", "isHomescreenOn", "", "isHomeButtonOn", "isToggleOn", "Lio/reactivex/rxjava3/annotations/NonNull;", "checkToggleState", "Lio/reactivex/rxjava3/core/Single;", "workSession", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class IndigoModeManagerImpl implements IndigoModeManager {
    public static final int $stable = 8;
    private final Lazy<TransporterSessionHelper> mTransporterSessionHelper;
    private final RemoteConfigFacade remoteConfigFacade;
    private final TransporterAttributeStore transporterAttributeStore;
    private final WeblabManager weblabManager;
    private final Lazy<WorkHourSession> workHourSession;

    public IndigoModeManagerImpl(WeblabManager weblabManager, RemoteConfigFacade remoteConfigFacade, TransporterAttributeStore transporterAttributeStore, Lazy<WorkHourSession> workHourSession, Lazy<TransporterSessionHelper> mTransporterSessionHelper) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfigFacade, "remoteConfigFacade");
        Intrinsics.checkNotNullParameter(transporterAttributeStore, "transporterAttributeStore");
        Intrinsics.checkNotNullParameter(workHourSession, "workHourSession");
        Intrinsics.checkNotNullParameter(mTransporterSessionHelper, "mTransporterSessionHelper");
        this.weblabManager = weblabManager;
        this.remoteConfigFacade = remoteConfigFacade;
        this.transporterAttributeStore = transporterAttributeStore;
        this.workHourSession = workHourSession;
        this.mTransporterSessionHelper = mTransporterSessionHelper;
    }

    private final Single<Boolean> checkToggleState(final WorkHourSession workSession) {
        TransporterSessionHelper transporterSessionHelper = this.mTransporterSessionHelper.get();
        Intrinsics.checkNotNullExpressionValue(transporterSessionHelper, "get(...)");
        Single<Boolean> singleOnErrorReturn = transporterSessionHelper.getSessionRepository().getTransporterSession().map(new Function() { // from class: com.amazon.rabbit.android.presentation.itinerary.toggles.IndigoModeManagerImpl.checkToggleState.1
            @Override // io.reactivex.rxjava3.functions.Function
            public final Boolean apply(Optional<SessionWrapper> sessionWrapper) {
                Intrinsics.checkNotNullParameter(sessionWrapper, "sessionWrapper");
                return Boolean.valueOf(IndigoModeManagerImpl.this.transporterAttributeStore.isTransporterOnDuty() && !(workSession.isEnabled() && workSession.isRTSAlreadyTriggered(sessionWrapper.get().getSession())));
            }
        }).onErrorReturn(new IndigoModeManagerImpl$$ExternalSyntheticLambda0());
        Intrinsics.checkNotNullExpressionValue(singleOnErrorReturn, "onErrorReturn(...)");
        return singleOnErrorReturn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean checkToggleState$lambda$0(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    @Override // com.amazon.rabbit.android.shared.itinerary.IndigoModeManager
    public boolean isHomeButtonOn() {
        return isHomescreenOn() && this.weblabManager.isTreatment(IndigoWeblabs.RABBIT_ANDROID_INDIGO_HOMESCREEN, "T1", "T3");
    }

    @Override // com.amazon.rabbit.android.shared.itinerary.IndigoModeManager
    public boolean isHomescreenOn() {
        if (this.transporterAttributeStore.getTransporterOperationalStatus() != OperationalStatus.ACTIVE || !this.remoteConfigFacade.isFeatureEnabled(PioneerRemoteConfig.INSTANCE.getGlobalLaunch()) || Intrinsics.areEqual(this.weblabManager.getTreatment(PioneerWeblab.RABBIT_ANDROID_PIONEER), "C")) {
            return false;
        }
        WeblabManager weblabManager = this.weblabManager;
        IndigoWeblabs indigoWeblabs = IndigoWeblabs.RABBIT_ANDROID_INDIGO_HOMESCREEN;
        if (weblabManager.isTreatment(indigoWeblabs, "T3", "T4")) {
            return true;
        }
        return this.weblabManager.isTreatment(indigoWeblabs, "T1", "T2") && this.remoteConfigFacade.isFeatureEnabled(RemoteFeature.ENABLE_INDIGO_HOMESCREEN);
    }

    @Override // com.amazon.rabbit.android.shared.itinerary.IndigoModeManager
    public boolean isToggleOn() {
        WorkHourSession workHourSession = this.workHourSession.get();
        Intrinsics.checkNotNullExpressionValue(workHourSession, "get(...)");
        Boolean boolBlockingGet = checkToggleState(workHourSession).blockingGet();
        Intrinsics.checkNotNullExpressionValue(boolBlockingGet, "blockingGet(...)");
        return boolBlockingGet.booleanValue();
    }
}
