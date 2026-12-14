package com.amazon.lastmile.itinerary.models;

import com.amazon.location.geofence.GeofenceManagerImpl;
import com.amazon.rabbit.android.remoteconfig.RemoteConfigAppBridgeComponent;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.withpersona.sdk2.camera.analyzers.IdFrontAnalyzer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes25.dex */
public final /* synthetic */ class Question$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Question$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Question._childSerializers$_anonymous_();
            case 1:
                return FulfillmentBasedItinerary._childSerializers$_anonymous_$5();
            case 2:
                return GeofenceManagerImpl.addressIdToGeofenceStateMap_delegate$lambda$0();
            case 3:
                return RemoteConfigAppBridgeComponent.provideRemoteConfigGateForAppScope$lambda$0();
            case 4:
                return Drawable0_commonMainKt.ic_dvic_ungrounded_stepvan_delegate$lambda$0();
            default:
                return IdFrontAnalyzer.textDetector_delegate$lambda$1();
        }
    }
}
