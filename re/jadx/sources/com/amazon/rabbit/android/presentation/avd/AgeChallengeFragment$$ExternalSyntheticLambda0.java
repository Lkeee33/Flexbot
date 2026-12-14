package com.amazon.rabbit.android.presentation.avd;

import android.view.View;
import com.amazon.lastmile.incidentreport.presentation.PhotoUploadCapturePresenter;
import com.amazon.rabbit.android.googleplayservices.UpdateAPKGooglePlayFragment;
import com.amazon.rabbit.android.onroad.presentation.displayqrcode.DisplayQRCodeView;
import com.amazon.rabbit.android.presentation.feedback.BusinessHoursOverviewFragment;
import com.amazon.rabbit.incidentreport.presentation.PhotoUploadCaptureRenderer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class AgeChallengeFragment$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ AgeChallengeFragment$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((AgeChallengeFragment) obj).lambda$onViewCreated$0(view);
                break;
            case 1:
                UpdateAPKGooglePlayFragment.setOnClick$lambda$1((UpdateAPKGooglePlayFragment) obj, view);
                break;
            case 2:
                DisplayQRCodeView.setup$lambda$0((DisplayQRCodeView) obj, view);
                break;
            case 3:
                ((BusinessHoursOverviewFragment) obj).onRowClicked(view);
                break;
            default:
                PhotoUploadCaptureRenderer.renderModel$lambda$0((PhotoUploadCapturePresenter.Model) obj, view);
                break;
        }
    }
}
