package com.amazon.rabbit.android.presentation.geofence;

import android.view.View;
import com.amazon.flex.scheduling.instantoffers.ui.InstantOfferAlertDialog;
import com.amazon.rabbit.android.dvic.presentation.dvicposttrip.DvicPostTripView;
import com.amazon.rabbit.android.presentation.presentgenericcontent.PresentGenericContentView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class GeofenceFragment$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ GeofenceFragment$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                GeofenceFragment.onCreateView$lambda$0((GeofenceFragment) obj, view);
                break;
            case 1:
                InstantOfferAlertDialog.lambda$1$0((InstantOfferAlertDialog) obj, view);
                break;
            case 2:
                DvicPostTripView._init_$lambda$0((DvicPostTripView) obj, view);
                break;
            default:
                PresentGenericContentView._init_$lambda$1((PresentGenericContentView) obj, view);
                break;
        }
    }
}
