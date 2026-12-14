package com.amazon.rabbit.android.react;

import android.app.Activity;
import android.view.View;
import com.amazon.flex.scheduling.instantoffers.ui.reach.InstantOfferReachBinder;
import com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails.AssignmentDetailsView;
import com.amazon.geo.mapsv2.mapssettings.MapsSettingsMenuManager;
import com.amazon.rabbit.android.presentation.pvd.PVDPartialDeliveryDialog;
import com.amazon.rabbit.android.presentation.wayfinding.scan.WayfindingScanView;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.instructions.CustomerReturnInstructionsView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class NativeToolbarModuleModule$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NativeToolbarModuleModule$$ExternalSyntheticLambda6(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                NativeToolbarModuleModule.setChatButtonVisible$lambda$0$0((Activity) obj, view);
                break;
            case 1:
                InstantOfferReachBinder.bind$lambda$1((InstantOfferReachBinder) obj, view);
                break;
            case 2:
                ((AssignmentDetailsView) obj).navigateUp();
                break;
            case 3:
                MapsSettingsMenuManager._init_$lambda$0((MapsSettingsMenuManager) obj, view);
                break;
            case 4:
                ((PVDPartialDeliveryDialog) obj).onGoBackButtonClicked();
                break;
            case 5:
                WayfindingScanView._init_$lambda$1((WayfindingScanView) obj, view);
                break;
            default:
                CustomerReturnInstructionsView._init_$lambda$0((CustomerReturnInstructionsView) obj, view);
                break;
        }
    }
}
