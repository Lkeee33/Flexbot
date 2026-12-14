package com.amazon.rabbit.android.geofence.geofencemap;

import android.view.View;
import com.amazon.rabbit.android.presentation.stops.ChromeItineraryStopDetailActivity;
import com.amazon.rabbit.android.securedelivery.offlinemodeguardraildialog.OfflineModeGuardrailDialogView;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class GeofenceMapView$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ GeofenceMapView$$ExternalSyntheticLambda2(Object obj, int i2) {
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
                ((ChromeItineraryStopDetailActivity) obj).handleBridgeToWorkButtonClick();
                break;
            default:
                OfflineModeGuardrailDialogView.buildModal$lambda$2$0$0((OfflineModeGuardrailDialogView) obj, view);
                break;
        }
    }
}
