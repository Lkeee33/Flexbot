package com.amazon.geospatial.ui;

import android.view.View;
import com.amazon.rabbit.android.communication.iris.media.attachmedia.AttachMediaView;
import com.amazon.rabbit.android.keyforbusiness.lockbox.unlockfailure.LockboxUnlockFailureView;
import com.amazon.rabbit.android.presentation.pickup.PackageSelectionListFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapViewExpandableWidget$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapViewExpandableWidget$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((MapViewExpandableWidget) obj).toggleExpansion();
                break;
            case 1:
                AttachMediaView._init_$lambda$0((AttachMediaView) obj, view);
                break;
            case 2:
                LockboxUnlockFailureView.lambda$0$2((LockboxUnlockFailureView) obj, view);
                break;
            default:
                PackageSelectionListFragment.onCreateView$lambda$3$0((PackageSelectionListFragment) obj, view);
                break;
        }
    }
}
