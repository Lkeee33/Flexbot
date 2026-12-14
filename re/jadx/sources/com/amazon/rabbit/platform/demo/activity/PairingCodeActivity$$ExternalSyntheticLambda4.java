package com.amazon.rabbit.platform.demo.activity;

import android.view.View;
import com.amazon.lastmile.dangeralert.presentation.DangerAlertConfirmPresenter;
import com.amazon.rabbit.android.dvic.presentation.drivertovehiclelegacy.entervin.EnterVINView;
import com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationView;
import com.amazon.rabbit.android.presentation.geofence.GeofenceActivity;
import com.amazon.rabbit.incidentreport.presentation.dangeralert.DangerAlertConfirmRenderer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes16.dex */
public final /* synthetic */ class PairingCodeActivity$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ PairingCodeActivity$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((PairingCodeActivity) obj).validateManualInput();
                break;
            case 1:
                EnterVINView._init_$lambda$0((EnterVINView) obj, view);
                break;
            case 2:
                GoToLocationView._init_$lambda$4((GoToLocationView) obj, view);
                break;
            case 3:
                ((GeofenceActivity) obj).openDetailDrawer();
                break;
            default:
                DangerAlertConfirmRenderer.renderModel$lambda$1((DangerAlertConfirmPresenter.Model.Confirm) obj, view);
                break;
        }
    }
}
