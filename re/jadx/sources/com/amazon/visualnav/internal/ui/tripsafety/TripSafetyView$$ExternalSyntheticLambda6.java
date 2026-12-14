package com.amazon.visualnav.internal.ui.tripsafety;

import android.view.KeyEvent;
import androidx.lifecycle.Observer;
import com.amazon.rabbit.android.presentation.itemverification.VerifyItemsActivity;
import com.amazon.rabbit.android.presentation.itemverification.model.ItemVerificationQuestionsData;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes18.dex */
public final /* synthetic */ class TripSafetyView$$ExternalSyntheticLambda6 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ KeyEvent.Callback f$0;

    public /* synthetic */ TripSafetyView$$ExternalSyntheticLambda6(KeyEvent.Callback callback, int i2) {
        this.$r8$classId = i2;
        this.f$0 = callback;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i2 = this.$r8$classId;
        KeyEvent.Callback callback = this.f$0;
        switch (i2) {
            case 0:
                TripSafetyView.tripSummaryObserver$lambda$0((TripSafetyView) callback, (String) obj);
                break;
            default:
                VerifyItemsActivity.initUIObservers$lambda$2((VerifyItemsActivity) callback, (ItemVerificationQuestionsData) obj);
                break;
        }
    }
}
