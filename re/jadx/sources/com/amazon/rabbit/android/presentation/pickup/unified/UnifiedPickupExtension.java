package com.amazon.rabbit.android.presentation.pickup.unified;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: UnifiedPickupExtension.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u000e\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\tH¦@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/unified/UnifiedPickupExtension;", ExifInterface.GPS_DIRECTION_TRUE, "R", "", "launch", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleResult", "result", "Lkotlin/Result;", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface UnifiedPickupExtension<T, R> {
    Object handleResult(Object obj, Continuation<? super Unit> continuation);

    Object launch(Continuation<? super Unit> continuation);

    Object stop(Continuation<? super Unit> continuation);
}
