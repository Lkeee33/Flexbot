package com.google.android.material.search;

import android.widget.EditText;
import androidx.camera.core.SurfaceOutput;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;
import com.amazon.rabbit.android.presentation.stops.PickupStopArrivalFragment;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorOverlayManager;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes12.dex */
public final /* synthetic */ class SearchView$$ExternalSyntheticLambda8 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ SearchView$$ExternalSyntheticLambda8(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                SearchView searchView = (SearchView) obj;
                EditText editText = searchView.editText;
                editText.clearFocus();
                ViewUtils.hideKeyboard(editText, searchView.useWindowInsetsController);
                break;
            case 1:
                ((SurfaceOutput) obj).close();
                break;
            case 2:
                ((NavigationActivity) obj).finishManually();
                break;
            case 3:
                ((PickupStopArrivalFragment) obj).takeSelfieCheck();
                break;
            default:
                PerfMonitorOverlayManager.onPerfIssueAdded$lambda$7$lambda$6((PerfMonitorOverlayManager) obj);
                break;
        }
    }
}
