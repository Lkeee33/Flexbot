package com.amazon.rabbit.android.react;

import android.view.View;
import com.amazon.rabbit.android.onroad.presentation.itemselectionlist.ItemSelectionListView;
import com.amazon.rabbit.android.presentation.geofence.GeofenceFragment;
import com.amazon.rabbit.android.presentation.presentgenericcontent.PresentGenericContentView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class NativeToolbarModuleModule$$ExternalSyntheticLambda11 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ NativeToolbarModuleModule$$ExternalSyntheticLambda11(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((NativeToolbarModuleModule) obj).sendEvent("onBackPressed");
                break;
            case 1:
                ItemSelectionListView._init_$lambda$1((ItemSelectionListView) obj, view);
                break;
            case 2:
                GeofenceFragment.onCreateView$lambda$1((GeofenceFragment) obj, view);
                break;
            default:
                PresentGenericContentView._init_$lambda$2((PresentGenericContentView) obj, view);
                break;
        }
    }
}
