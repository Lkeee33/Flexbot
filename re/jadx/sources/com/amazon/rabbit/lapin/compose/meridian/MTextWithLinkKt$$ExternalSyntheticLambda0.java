package com.amazon.rabbit.lapin.compose.meridian;

import android.view.View;
import com.amazon.rabbit.android.compliance.driverslicense.enter.EnterDLView;
import com.amazon.rabbit.android.delivery.enterrecipientinfo.EnterRecipientInfoView;
import com.amazon.rabbit.platform.authentication.ui.brics.mfaverificationoptions.MFAVerificationOptionsView;
import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyView;
import com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner$$ExternalSyntheticLambda1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class MTextWithLinkKt$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MTextWithLinkKt$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Function0) obj).invoke();
                break;
            case 1:
                EnterDLView._init_$lambda$1((EnterDLView) obj, view);
                break;
            case 2:
                EnterRecipientInfoView.render$lambda$3((EnterRecipientInfoView) obj, view);
                break;
            case 3:
                MFAVerificationOptionsView.setUpVerificationOptionsClickEventHandlers$lambda$1((MFAVerificationOptionsView) obj, view);
                break;
            case 4:
                TripSafetyView._init_$lambda$0((TripSafetyView) obj, view);
                break;
            default:
                ((CameraScreenRunner$$ExternalSyntheticLambda1) obj).invoke();
                break;
        }
    }
}
