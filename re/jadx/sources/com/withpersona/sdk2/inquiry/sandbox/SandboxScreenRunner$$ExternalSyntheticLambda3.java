package com.withpersona.sdk2.inquiry.sandbox;

import android.app.Dialog;
import android.view.View;
import com.amazon.rabbit.activityhub.standingsV3.details.StandingDetailsViewV3;
import com.amazon.rabbit.android.compliance.medcard.capture.CaptureMedCardView;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;
import com.amazon.rabbit.android.securedelivery.operatesecuredeliverysteps.OperateSecureDeliveryStepsView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class SandboxScreenRunner$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SandboxScreenRunner$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Dialog) obj).dismiss();
                break;
            case 1:
                StandingDetailsViewV3.renderIssueCenterButton$lambda$0((StandingDetailsViewV3) obj, view);
                break;
            case 2:
                ((CaptureMedCardView) obj).toggleFlash();
                break;
            case 3:
                RabbitDrawerManager.setupMessageBus$lambda$0$0((RabbitDrawerManager) obj, view);
                break;
            case 4:
                OperateSecureDeliveryStepsView._init_$lambda$0((OperateSecureDeliveryStepsView) obj, view);
                break;
            default:
                ((Function0) obj).invoke();
                break;
        }
    }
}
