package com.amazon.rabbit.android.presentation.legal;

import android.view.View;
import com.amazon.maps.engagement.widget.annotation.AnnotationView;
import com.amazon.rabbit.android.presentation.arrivalscan.RouteScanGuidelinesActivity;
import com.amazon.rabbit.android.presentation.pickup.PackageSelectionFragment;
import com.amazon.rabbit.android.stopdetail.header.PresentStopDetailHeaderView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class LegalFragment$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LegalFragment$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                LegalFragment.onCreateView$lambda$0$2((LegalFragment) obj, view);
                break;
            case 1:
                ((AnnotationView) obj).requestFocus();
                break;
            case 2:
                RouteScanGuidelinesActivity.onCreate$lambda$2((RouteScanGuidelinesActivity) obj, view);
                break;
            case 3:
                ((PackageSelectionFragment) obj).lambda$onCreateView$0(view);
                break;
            case 4:
                PresentStopDetailHeaderView._init_$lambda$2((PresentStopDetailHeaderView) obj, view);
                break;
            default:
                ((RDSModal) obj).dismiss();
                break;
        }
    }
}
