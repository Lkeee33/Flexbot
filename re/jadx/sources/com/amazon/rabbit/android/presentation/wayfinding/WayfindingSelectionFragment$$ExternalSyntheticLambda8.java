package com.amazon.rabbit.android.presentation.wayfinding;

import android.content.DialogInterface;
import com.amazon.rabbit.android.lasthundredyards.substopselection.SubstopSelectionRouter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class WayfindingSelectionFragment$$ExternalSyntheticLambda8 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ WayfindingSelectionFragment$$ExternalSyntheticLambda8(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        int i3 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i3) {
            case 0:
                WayfindingSelectionFragment.showSelectionWarning$lambda$0((WayfindingSelectionFragment) obj, dialogInterface, i2);
                break;
            default:
                SubstopSelectionRouter.showSelectionWarning$lambda$0((SubstopSelectionRouter) obj, dialogInterface, i2);
                break;
        }
    }
}
