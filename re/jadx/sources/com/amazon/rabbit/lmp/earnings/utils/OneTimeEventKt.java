package com.amazon.rabbit.lmp.earnings.utils;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: OneTimeEvent.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0002H\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"toOneTimeEvent", "Lcom/amazon/rabbit/lmp/earnings/utils/OneTimeEvent;", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/Object;)Lcom/amazon/rabbit/lmp/earnings/utils/OneTimeEvent;", "LMPEarningsViewAndroidLibrary_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class OneTimeEventKt {
    public static final <T> OneTimeEvent<T> toOneTimeEvent(T t2) {
        return new OneTimeEvent<>(t2);
    }
}
