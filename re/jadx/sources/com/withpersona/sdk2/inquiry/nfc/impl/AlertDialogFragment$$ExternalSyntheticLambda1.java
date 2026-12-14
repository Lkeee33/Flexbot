package com.withpersona.sdk2.inquiry.nfc.impl;

import android.view.View;
import com.amazon.geospatial.offline.ui.OfflineRegionContentItem;
import com.amazon.geospatial.offline.ui.OfflineRegionItemViewHolder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class AlertDialogFragment$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Comparable f$1;

    public /* synthetic */ AlertDialogFragment$$ExternalSyntheticLambda1(Object obj, Comparable comparable, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = comparable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                AlertDialogFragment.onViewCreated$lambda$8$lambda$3((AlertDialogFragment) this.f$0, (String) this.f$1, view);
                break;
            default:
                OfflineRegionItemViewHolder.bind$lambda$6((OfflineRegionItemViewHolder) this.f$0, (OfflineRegionContentItem) this.f$1, view);
                break;
        }
    }
}
