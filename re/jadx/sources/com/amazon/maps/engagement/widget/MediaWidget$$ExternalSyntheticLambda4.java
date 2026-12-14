package com.amazon.maps.engagement.widget;

import android.view.View;
import com.amazon.rabbit.android.presentation.alert.useralert.BaseUserAlertFragment;
import com.amazon.rabbit.pickup.declineroutemodal.DeclineRouteModalView;
import com.scandit.datacapture.barcode.internal.module.count.ui.viewholders.q;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MediaWidget$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MediaWidget$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((MediaWidget) obj).deleteMediaAndUpdateState();
                break;
            case 1:
                ((BaseUserAlertFragment) obj).onAlertAcknowledged();
                break;
            case 2:
                DeclineRouteModalView.secondaryButtonClick$lambda$0((DeclineRouteModalView) obj, view);
                break;
            default:
                q.a((q) obj, view);
                break;
        }
    }
}
