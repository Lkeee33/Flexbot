package com.amazon.flex.scheduling.offers.utils;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneTimeEvent.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0002H\u0002¢\u0006\u0002\u0010\u0003\u001a1\u0010\u0004\u001a\u0004\u0018\u0001H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"toOneTimeEvent", "Lcom/amazon/flex/scheduling/offers/utils/OneTimeEvent;", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/Object;)Lcom/amazon/flex/scheduling/offers/utils/OneTimeEvent;", "consume", "block", "Lkotlin/Function1;", "", "(Lcom/amazon/flex/scheduling/offers/utils/OneTimeEvent;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class OneTimeEventKt {
    public static final <T> T consume(OneTimeEvent<T> oneTimeEvent, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(oneTimeEvent, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        T value$FlexScheduling_Kotlin_release = oneTimeEvent.getValue$FlexScheduling_Kotlin_release();
        if (value$FlexScheduling_Kotlin_release == null) {
            return null;
        }
        block.invoke(value$FlexScheduling_Kotlin_release);
        return value$FlexScheduling_Kotlin_release;
    }

    public static final <T> OneTimeEvent<T> toOneTimeEvent(T t2) {
        return new OneTimeEvent<>(t2);
    }
}
