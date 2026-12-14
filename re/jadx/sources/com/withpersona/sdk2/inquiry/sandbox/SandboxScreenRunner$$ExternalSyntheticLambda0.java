package com.withpersona.sdk2.inquiry.sandbox;

import android.view.View;
import com.amazon.rabbit.android.geofence.geofencemap.GeofenceMapView;
import com.amazon.rds.modal.RDSModal;
import com.withpersona.sdk2.inquiry.sandbox.databinding.Pi2SandboxOverlayBinding;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class SandboxScreenRunner$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ SandboxScreenRunner$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                SandboxScreenRunner.showRendering$lambda$4$lambda$0((SandboxScreen) this.f$0, (Pi2SandboxOverlayBinding) this.f$1, view);
                break;
            default:
                GeofenceMapView.showEnableCorrectionModal$lambda$1((GeofenceMapView) this.f$0, (RDSModal) this.f$1, view);
                break;
        }
    }
}
