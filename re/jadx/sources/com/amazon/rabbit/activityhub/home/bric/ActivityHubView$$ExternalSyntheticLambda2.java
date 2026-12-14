package com.amazon.rabbit.activityhub.home.bric;

import android.content.DialogInterface;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.rabbit.android.presentation.sync.SyncFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class ActivityHubView$$ExternalSyntheticLambda2 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ActivityHubView$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ActivityHubView.setDialogDismissListeners$lambda$2((ActivityHubView) obj, dialogInterface);
                break;
            default:
                ((SyncFragment) obj).onSyncFailed(ErrorCode.SYNC_CANCELLED);
                break;
        }
    }
}
