package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import androidx.compose.foundation.MagnifierNode$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.accesspoints.presentation.packageconfirmation.PackageConfirmationView;
import com.amazon.rabbit.android.geofence.bric.instructions.GeofenceInstructionsView;
import com.amazon.rabbit.android.presentation.view.MultipleAccessCodesView;
import com.amazon.rabbit.routeassignment.presentation.routereadywithoutcart.AutoAssignRouteReadyWithoutCartView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class OptionsDialog$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ OptionsDialog$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((OptionsDialog) obj).lambda$onCreateView$2(view);
                break;
            case 1:
                PackageConfirmationView._init_$lambda$1((PackageConfirmationView) obj, view);
                break;
            case 2:
                GeofenceInstructionsView._init_$lambda$0((GeofenceInstructionsView) obj, view);
                break;
            case 3:
                ((MultipleAccessCodesView) obj).lambda$inflateView$0(view);
                break;
            case 4:
                AutoAssignRouteReadyWithoutCartView.launchSeaChangeRouteOverviewScreen$lambda$0((AutoAssignRouteReadyWithoutCartView) obj, view);
                break;
            default:
                ((MagnifierNode$$ExternalSyntheticLambda2) obj).invoke();
                break;
        }
    }
}
