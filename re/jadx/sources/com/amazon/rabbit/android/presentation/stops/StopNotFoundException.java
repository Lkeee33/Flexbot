package com.amazon.rabbit.android.presentation.stops;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: CanceledStopViewModel.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/presentation/stops/StopNotFoundException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "stopKey", "", "<init>", "(Ljava/lang/String;)V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StopNotFoundException extends RuntimeException {
    public static final int $stable = 8;

    public StopNotFoundException(String str) {
        super(CursorUtil$$ExternalSyntheticOutline0.m(str, "stopKey", "Stop not found for key: ", str));
    }
}
