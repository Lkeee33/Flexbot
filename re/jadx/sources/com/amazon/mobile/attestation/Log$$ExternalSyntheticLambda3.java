package com.amazon.mobile.attestation;

import androidx.compose.material.SwipeableKt;
import com.amazon.lastmile.itinerary.models.ItineraryQueries;
import com.amazon.meridian.compose.select.MeridianSelectOption;
import com.amazon.meridian.compose.select.PreviewsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class Log$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ Log$$ExternalSyntheticLambda3(int i2) {
        this.$r8$classId = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Log.d$lambda$0((String) obj);
            case 1:
                return Boolean.valueOf(SwipeableKt.rememberSwipeableState$lambda$0$0(obj));
            case 2:
                return ItineraryQueries.addStopPosition$lambda$1((Function1) obj);
            default:
                return PreviewsKt.ClosedSelect$lambda$14$lambda$11$lambda$10((MeridianSelectOption) obj);
        }
    }
}
