package com.amazon.rabbit.android.updater;

import android.view.View;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.wastelaunch.WasteLaunchView;
import com.amazon.rabbit.android.lasthundredyards.substopselection.SubstopSelectionView;
import com.amazon.rabbit.android.presentation.geofence.GeofenceActivity;
import com.amazon.rabbitjj.jackjack.rabbit.SafetyInstructionsDialogFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class FetchItemInfoActivity$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ FetchItemInfoActivity$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((FetchItemInfoActivity) obj).lambda$onFetchDisconnected$0(view);
                break;
            case 1:
                WasteLaunchView._init_$lambda$0((WasteLaunchView) obj, view);
                break;
            case 2:
                SubstopSelectionView._init_$lambda$2((SubstopSelectionView) obj, view);
                break;
            case 3:
                ((GeofenceActivity) obj).closeDetailDrawer();
                break;
            default:
                ((SafetyInstructionsDialogFragment) obj).dismiss();
                break;
        }
    }
}
