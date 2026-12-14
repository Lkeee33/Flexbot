package com.amazon.rabbit.android.geofence.geofencemap;

import android.view.View;
import com.amazon.rabbit.activityhub.standingsV3.details.StandingDetailsViewV3;
import com.amazon.rabbit.android.compliance.medcard.review.MedCardPhotoReviewView;
import com.amazon.rabbit.android.securedelivery.operatesecuredeliverysteps.OperateSecureDeliveryStepsView;
import com.amazon.rabbit.platform.authentication.ui.brics.signinemail.SignInUsernameView;
import com.amazon.rds.modal.RDSModal;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class GeofenceMapView$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ GeofenceMapView$$ExternalSyntheticLambda6(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((RDSModal) obj).dismiss();
                break;
            case 1:
                StandingDetailsViewV3.renderRecordKeeping$lambda$0((StandingDetailsViewV3) obj, view);
                break;
            case 2:
                MedCardPhotoReviewView._init_$lambda$1((MedCardPhotoReviewView) obj, view);
                break;
            case 3:
                OperateSecureDeliveryStepsView._init_$lambda$2((OperateSecureDeliveryStepsView) obj, view);
                break;
            case 4:
                SignInUsernameView.setContinueButton$lambda$0((SignInUsernameView) obj, view);
                break;
            default:
                ((Function0) obj).invoke();
                break;
        }
    }
}
