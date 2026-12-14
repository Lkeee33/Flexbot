package com.amazon.rabbit.lmp.earnings.utils;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneTimeEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\t\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\f\u001a\u0004\u0018\u00018\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0003\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/lmp/earnings/utils/OneTimeEvent;", ExifInterface.GPS_DIRECTION_TRUE, "", "value", "<init>", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "isConsumed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getValue", "getValue$LMPEarningsViewAndroidLibrary_release", "()Ljava/lang/Object;", "consume", "block", "Lkotlin/Function1;", "", "consume$LMPEarningsViewAndroidLibrary_release", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "LMPEarningsViewAndroidLibrary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OneTimeEvent<T> {
    private final AtomicBoolean isConsumed = new AtomicBoolean(false);
    private final T value;

    public OneTimeEvent(T t2) {
        this.value = t2;
    }

    public final T consume$LMPEarningsViewAndroidLibrary_release(Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        T value$LMPEarningsViewAndroidLibrary_release = getValue$LMPEarningsViewAndroidLibrary_release();
        if (value$LMPEarningsViewAndroidLibrary_release == null) {
            return null;
        }
        block.invoke(value$LMPEarningsViewAndroidLibrary_release);
        return value$LMPEarningsViewAndroidLibrary_release;
    }

    public final T getValue$LMPEarningsViewAndroidLibrary_release() {
        if (this.isConsumed.compareAndSet(false, true)) {
            return this.value;
        }
        return null;
    }
}
