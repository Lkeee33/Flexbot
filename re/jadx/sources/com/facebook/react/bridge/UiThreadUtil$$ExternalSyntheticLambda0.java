package com.facebook.react.bridge;

import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import com.amazon.geo.routingv2.listeners.LaneGuidanceListenerImpl;
import com.amazon.lastmile.itinerary.models.itemquestions.QuestionMetaData;
import com.amazon.majixplatform.internal.SharedPreferenceConstants;
import com.amazon.rabbit.dvic.kmp.impl.resources.String0_commonMainKt;
import com.amazon.safeguard.enforcementprovider.api.TedpEnforcementList;
import com.amplifyframework.core.configuration.AmplifyOutputsDataImpl;
import com.swmansion.gesturehandler.RNGestureHandlerPackage;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class UiThreadUtil$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ UiThreadUtil$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return UiThreadUtil.mainHandler_delegate$lambda$0();
            case 1:
                return SaveableStateRegistryKt.LocalSaveableStateRegistry$lambda$0();
            case 2:
                return LaneGuidanceListenerImpl.addLaneGuidanceListener$lambda$0();
            case 3:
                return QuestionMetaData._childSerializers$_anonymous_$1();
            case 4:
                return SharedPreferenceConstants.metadataPersist_delegate$lambda$0();
            case 5:
                return String0_commonMainKt.dot_navi_message_delegate$lambda$0();
            case 6:
                return TedpEnforcementList._childSerializers$_anonymous_();
            case 7:
                return AmplifyOutputsDataImpl.Auth.Oauth._childSerializers$_anonymous_();
            default:
                return RNGestureHandlerPackage.viewManagers_delegate$lambda$0();
        }
    }
}
