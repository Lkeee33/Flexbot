package com.amazon.rabbit.android.presentation.home.dsp;

import android.text.InputFilter;
import com.amazon.rabbit.android.data.stops.model.Stop;
import com.amazon.rabbit.android.presentation.delivery.DeliveryRecipientSelectionFragment;
import java.util.function.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class WaitForWorkActivity$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WaitForWorkActivity$$ExternalSyntheticLambda0(int i2) {
        this.$r8$classId = i2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return WaitForWorkActivity.lambda$hasExecutablePickupStop$0((Stop) obj);
            default:
                return DeliveryRecipientSelectionFragment.lambda$setupInfoEntryView$2((InputFilter) obj);
        }
    }
}
