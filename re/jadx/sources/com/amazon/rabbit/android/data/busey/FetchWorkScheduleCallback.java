package com.amazon.rabbit.android.data.busey;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchWorkScheduleCallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/rabbit/android/data/busey/FetchWorkScheduleCallback;", "Lcom/amazon/rabbit/android/data/busey/BuseyCallback;", "<init>", "()V", "getId", "Lcom/amazon/rabbit/android/data/busey/BuseyAsyncTask$BuseySyncTypes;", "isEqual", "", "buseySyncTypes", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class FetchWorkScheduleCallback implements BuseyCallback {
    public static final int $stable = 0;

    @Override // com.amazon.rabbit.android.data.busey.BuseyCallback
    public BuseyAsyncTask.BuseySyncTypes getId() {
        return BuseyAsyncTask.BuseySyncTypes.FetchWorkingSchedule;
    }

    @Override // com.amazon.rabbit.android.data.busey.BuseyCallback
    public boolean isEqual(BuseyAsyncTask.BuseySyncTypes buseySyncTypes) {
        Intrinsics.checkNotNullParameter(buseySyncTypes, "buseySyncTypes");
        return buseySyncTypes.compareTo(BuseyAsyncTask.BuseySyncTypes.FetchWorkingSchedule) == 0;
    }
}
