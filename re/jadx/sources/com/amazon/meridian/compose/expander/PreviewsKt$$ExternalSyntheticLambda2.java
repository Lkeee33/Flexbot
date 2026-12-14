package com.amazon.meridian.compose.expander;

import androidx.window.embedding.SafeActivityEmbeddingComponentProvider;
import com.amazon.eva.core.interfaces.eventTypes.AtStopSpeedingNotification;
import com.amazon.lastmile.routepause.models.RoutePauseRecordItineraryActionData;
import com.amazon.mobile.attestation.AttestationManagerKt;
import com.amazon.rabbit.dvic.kmp.impl.resources.String1_commonMainKt;
import com.amazon.visualnav.internal.ui.NavigationNotificationV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class PreviewsKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PreviewsKt$$ExternalSyntheticLambda2(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException {
        boolean zIsMethodSplitInfoGetTokenValid$lambda$28;
        switch (this.$r8$classId) {
            case 0:
                return Unit.INSTANCE;
            case 1:
                return Unit.INSTANCE;
            case 2:
                zIsMethodSplitInfoGetTokenValid$lambda$28 = SafeActivityEmbeddingComponentProvider.isMethodSplitInfoGetTokenValid$lambda$28();
                break;
            case 3:
                return AtStopSpeedingNotification._childSerializers$_anonymous_();
            case 4:
                return Unit.INSTANCE;
            case 5:
                return RoutePauseRecordItineraryActionData._childSerializers$_anonymous_();
            case 6:
                zIsMethodSplitInfoGetTokenValid$lambda$28 = AttestationManagerKt.AttestationManager$lambda$2();
                break;
            case 7:
                return String1_commonMainKt.take_photo_retake_delegate$lambda$0();
            default:
                return NavigationNotificationV2.buildNotification$lambda$0();
        }
        return Boolean.valueOf(zIsMethodSplitInfoGetTokenValid$lambda$28);
    }
}
