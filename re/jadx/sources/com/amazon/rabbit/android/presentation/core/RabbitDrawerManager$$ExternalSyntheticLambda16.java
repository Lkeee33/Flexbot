package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import com.amazon.rabbit.activityhub.standingsV3.details.StandingDetailsViewV3;
import com.amazon.rabbit.android.securedelivery.operatesecuredeliverysteps.OperateSecureDeliveryStepsView;
import com.amazon.rabbit.platform.authentication.ui.brics.signinemail.SignInUsernameView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda16 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda16(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RabbitDrawerManager) obj).showDebugGeocoderCountryDialog();
                break;
            case 1:
                StandingDetailsViewV3.renderFAQSection$lambda$0((StandingDetailsViewV3) obj, view);
                break;
            case 2:
                OperateSecureDeliveryStepsView._init_$lambda$1((OperateSecureDeliveryStepsView) obj, view);
                break;
            case 3:
                SignInUsernameView.setSignUpButtonEventHandler$lambda$0((SignInUsernameView) obj, view);
                break;
            default:
                ((Function0) obj).invoke();
                break;
        }
    }
}
