package com.amazon.rabbit.android.geofence.geofencemap;

import android.view.View;
import com.amazon.rabbit.chat.adapter.ChatAdapter;
import com.amazon.rabbit.chat.bric.ChatMessage;
import com.amazon.rds.modal.RDSModal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class GeofenceMapView$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ GeofenceMapView$$ExternalSyntheticLambda5(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                GeofenceMapView.showCheckCorrectionModal$lambda$0((GeofenceMapView) this.f$0, (RDSModal) this.f$1, view);
                break;
            default:
                ChatAdapter.AssistantViewHolder.bind$lambda$0((ChatMessage) this.f$0, (ChatAdapter.AssistantViewHolder) this.f$1, view);
                break;
        }
    }
}
