package com.amazon.rabbit.android.geofence.geofencemap;

import android.content.Context;
import android.view.View;
import com.amazon.rabbit.android.onroad.core.utils.GeofenceAlertDialog;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class GeofenceMapView$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ GeofenceMapView$$ExternalSyntheticLambda4(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                GeofenceMapView._init_$lambda$2((GeofenceMapView) this.f$0, (Context) this.f$1, view);
                break;
            default:
                GeofenceAlertDialog.show$lambda$0((GeofenceAlertDialog) this.f$0, (Function0) this.f$1, view);
                break;
        }
    }
}
