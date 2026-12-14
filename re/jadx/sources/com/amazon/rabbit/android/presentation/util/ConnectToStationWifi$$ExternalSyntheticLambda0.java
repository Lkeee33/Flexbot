package com.amazon.rabbit.android.presentation.util;

import android.content.DialogInterface;
import android.net.wifi.WifiManager;
import android.widget.EditText;
import com.amazon.rabbit.android.presentation.dialog.EditWeblabTreatmentDialogKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class ConnectToStationWifi$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ ConnectToStationWifi$$ExternalSyntheticLambda0(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        switch (this.$r8$classId) {
            case 0:
                ConnectToStationWifi.maybeLaunchAddStationWifiSSIDDialog$lambda$0((ConnectToStationWifi) this.f$0, (WifiManager) this.f$1, dialogInterface, i2);
                break;
            default:
                EditWeblabTreatmentDialogKt.createEditWeblabTreatmentDialog$lambda$2((Function1) this.f$0, (EditText) this.f$1, dialogInterface, i2);
                break;
        }
    }
}
