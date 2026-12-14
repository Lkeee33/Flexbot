package com.amazon.flex.scheduling.offers.utils;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: OneTimeEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0010\u0010\u0003\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/offers/utils/OneTimeEvent;", ExifInterface.GPS_DIRECTION_TRUE, "", "value", "<init>", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "isConsumed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getValue", "getValue$FlexScheduling_Kotlin_release", "()Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OneTimeEvent<T> {
    public static final int $stable = 8;
    private final AtomicBoolean isConsumed = new AtomicBoolean(false);
    private final T value;

    public OneTimeEvent(T t2) {
        this.value = t2;
    }

    public final T getValue$FlexScheduling_Kotlin_release() {
        if (this.isConsumed.compareAndSet(false, true)) {
            return this.value;
        }
        return null;
    }
}
