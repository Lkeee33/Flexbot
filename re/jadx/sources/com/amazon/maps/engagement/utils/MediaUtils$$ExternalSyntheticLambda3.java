package com.amazon.maps.engagement.utils;

import androidx.compose.foundation.text.TextLinkScope;
import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.lastmile.itinerary.models.ExtraHaulPickupPackage;
import com.amazon.lastmile.itinerary.models.NodeMetaData;
import com.amazon.lastmile.mobile.network.crypto.handshake.HandshakeMessage;
import com.amazon.location.engine.DefaultLocationProvider;
import com.amazon.rabbit.android.data.deviceeligibility.DeviceEligibilityRulesConfigModel;
import com.amazon.rabbit.dvic.kmp.impl.resources.Drawable0_commonMainKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.rabbit.issuecenter.statemachine.IssueCenterStateMachineSynchronizer;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MediaUtils$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaUtils$$ExternalSyntheticLambda3(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return MediaUtils.decodeEncryptedBitmap$lambda$0();
            case 1:
                return TextLinkScope.textRange$lambda$0$0();
            case 2:
                return Boolean.valueOf(SafeActivityEmbeddingComponentProvider.isClassActivityStackTokenValid$lambda$36());
            case 3:
                return ExtraHaulPickupPackage._childSerializers$_anonymous_();
            case 4:
                return NodeMetaData._childSerializers$_anonymous_$0();
            case 5:
                return HandshakeMessage._childSerializers$_anonymous_();
            case 6:
                return DefaultLocationProvider.locationUpdateListenerList_delegate$lambda$0();
            case 7:
                return DeviceEligibilityRulesConfigModel.Rule.DenyListFirmwares._childSerializers$_anonymous_();
            case 8:
                return Drawable0_commonMainKt.ic_dvcr_front_van_delegate$lambda$0();
            case 9:
                return String1_commonMainKt.rescan_vehicle_inactive_message_delegate$lambda$0();
            case 10:
                return IssueCenterStateMachineSynchronizer.loadStateMachineStream$lambda$1();
            case 11:
                return Unit.INSTANCE;
            case 12:
                return ScreenDummyLayoutHelper.requireReactContext$lambda$0();
            default:
                return Unit.INSTANCE;
        }
    }
}
